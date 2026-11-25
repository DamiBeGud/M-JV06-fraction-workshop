package study.fractions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FractionTests {
    @Test void reducesSignsAndZero() {
        assertEquals(new Fraction(-7, 3), Fraction.reduce(14, -6));
        assertEquals(new Fraction(0, 1), Fraction.reduce(0, -12));
        assertNotEquals(Fraction.reduce(1, 3), Fraction.reduce(1, 2));
    }

    @Test void rejectsZeroDenominator() {
        assertThrows(IllegalArgumentException.class, () -> Fraction.reduce(0, 0));
    }
}
