package lab1;

public final class VariantRemainders {
    private VariantRemainders() {}

    public static int mod(int value, int divisor) {
        if (divisor <= 0) throw new IllegalArgumentException("Divisor must be > 0");
        int r = value % divisor;
        return r < 0 ? r + divisor : r;
    }
}
