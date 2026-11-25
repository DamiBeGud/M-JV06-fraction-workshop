package study.fractions;

import java.util.Map;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
class ComparisonController {
    record Operand(
        @NotNull @Min(-1_000_000) @Max(1_000_000) Long numerator,
        @NotNull @Min(-1_000_000) @Max(1_000_000) Long denominator
    ) {}
    record ComparisonRequest(@NotNull @Valid Operand left, @NotNull @Valid Operand right) {}
    record Comparison(Fraction left, Fraction right, boolean equal) {}

    @GetMapping("/health/live")
    Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @PostMapping("/compare")
    Comparison compare(@Valid @RequestBody ComparisonRequest request) {
        if (request.left().denominator() == 0 || request.right().denominator() == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "zero_denominator");
        }
        Fraction left = Fraction.reduce(request.left().numerator(), request.left().denominator());
        Fraction right = Fraction.reduce(request.right().numerator(), request.right().denominator());
        return new Comparison(left, right, left.equals(right));
    }
}
