package lab1;

public final class RowAverages {
    private RowAverages() {}

    public static double[] of(double[][] matrix) {
        MatrixFormat.validateRectangular(matrix);

        int rows = matrix.length;
        int cols = matrix[0].length;
        if (cols == 0) throw new IllegalArgumentException("Matrix must have at least 1 column");

        double[] avg = new double[rows];
        for (int i = 0; i < rows; i++) {
            double sum = 0.0;
            for (int j = 0; j < cols; j++) sum += matrix[i][j];
            avg[i] = sum / cols;
        }
        return avg;
    }
}
