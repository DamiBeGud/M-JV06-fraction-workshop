package study.fractions;

record Fraction(long numerator, long denominator) {
    static Fraction reduce(long numerator, long denominator) {
        if (denominator == 0) throw new IllegalArgumentException("zero_denominator");
        long first = Math.abs(numerator);
        long second = Math.abs(denominator);
        while (second != 0) {
            long remainder = first % second;
            first = second;
            second = remainder;
        }
        long divisor = denominator > 0 ? first : -first;
        return new Fraction(numerator / divisor, denominator / divisor);
    }
}
