package lab1;

public final class MatrixFormat {
    private MatrixFormat() {}

    public static void validateRectangular(double[][] m) {
        if (m == null) throw new IllegalArgumentException("Matrix is null");
        if (m.length == 0) throw new IllegalArgumentException("Matrix has 0 rows");
        if (m[0] == null) throw new IllegalArgumentException("Row 0 is null");

        int cols = m[0].length;
        for (int i = 0; i < m.length; i++) {
            if (m[i] == null) throw new IllegalArgumentException("Row " + i + " is null");
            if (m[i].length != cols) {
                throw new IllegalArgumentException(
                        "Matrix is not rectangular: row " + i + " has " + m[i].length + " cols, expected " + cols);
            }
        }
    }

    public static void print(double[][] m) {
        validateRectangular(m);
        for (double[] row : m) {
            for (double v : row) {
                System.out.printf("%12.6f", v);
            }
            System.out.println();
        }
    }
}
