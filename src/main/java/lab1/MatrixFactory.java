package lab1;

import java.util.Random;

public final class MatrixFactory {
    private MatrixFactory() {}

    public static double[][] randomMatrix(int rows, int cols, double minInclusive, double maxExclusive, Random rng) {
        if (rows <= 0 || cols <= 0) throw new IllegalArgumentException("rows and cols must be > 0");
        if (rng == null) throw new IllegalArgumentException("rng is null");
        if (!(minInclusive < maxExclusive)) throw new IllegalArgumentException("minInclusive must be < maxExclusive");

        double[][] m = new double[rows][cols];
        double span = maxExclusive - minInclusive;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = minInclusive + span * rng.nextDouble();
            }
        }
        return m;
    }
}
