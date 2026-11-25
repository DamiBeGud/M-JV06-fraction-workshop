package study.fractions;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = "server.address=127.0.0.1")
class HttpTests {
    @Value("${local.server.port}") int port;

    private HttpResponse<String> compare(String payload) throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/compare"))
            .timeout(Duration.ofSeconds(3))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(payload)).build();
        return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
    }

    @Test void returnsReducedEquivalentFractions() throws Exception {
        var response = compare("""
            {"left":{"numerator":9,"denominator":21},"right":{"numerator":-3,"denominator":-7}}
            """);
        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("\"left\":{\"numerator\":3,\"denominator\":7}"));
        assertTrue(response.body().contains("\"right\":{\"numerator\":3,\"denominator\":7}"));
        assertTrue(response.body().contains("\"equal\":true"));
    }

    @Test void rejectsMissingOrMalformedValues() throws Exception {
        assertEquals(400, compare("""
            {"left":{"numerator":3,"denominator":0},"right":{"numerator":9,"denominator":11}}
            """).statusCode());
        assertEquals(400, compare("""
            {"left":{"numerator":1.25,"denominator":3},"right":{"numerator":1,"denominator":3}}
            """).statusCode());
    }
}
