# Fraction Workshop

An internal Spring Boot service that compares two fractions using exact integer arithmetic. The Maven build targets Java 17. Use `mvn -B test` or `mvn -B package`, then `java -jar target/fraction-workshop-0.1.0.jar`.

The server listens on all interfaces on port 8306 by default and accepts `PORT` as an override. `GET /health/live` returns health. `POST /compare` takes `left` and `right` objects containing integer `numerator` and `denominator`, then returns the reduced operands and an `equal` flag. Denominators are positive in the response. Zero denominators are invalid.

AI-assisted benchmark source. The HTTP test uses a loopback port assigned by the test runtime.
