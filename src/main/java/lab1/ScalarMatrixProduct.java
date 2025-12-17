package lab1;

public final class ScalarMatrixProduct {
    private ScalarMatrixProduct() {}

    public static double[][] multiply(double scalar, double[][] matrix) {
        MatrixFormat.validateRectangular(matrix);

        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] out = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                out[i][j] = scalar * matrix[i][j];
            }
        }
        return out;
    }
}
