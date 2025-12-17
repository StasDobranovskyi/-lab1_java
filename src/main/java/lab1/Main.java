package lab1;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        final int recordBookNumber = 3605;

        final int c5 = VariantRemainders.mod(recordBookNumber, 5);
        final int c7 = VariantRemainders.mod(recordBookNumber, 7);
        final int c11 = VariantRemainders.mod(recordBookNumber, 11);

        System.out.println("Record book number: " + recordBookNumber);
        System.out.println("C5  = " + c5);
        System.out.println("C7  = " + c7);
        System.out.println("C11 = " + c11);
        System.out.println();

        final int rows = 4;
        final int cols = 5;
        final double a = 2.5;

        final Random rng = new Random(3605L);
        final double[][] b = MatrixFactory.randomMatrix(rows, cols, -10.0, 10.0, rng);

        System.out.println("Matrix B:");
        MatrixFormat.print(b);
        System.out.println();

        final double[][] c = ScalarMatrixProduct.multiply(a, b);

        System.out.println("Constant a = " + a);
        System.out.println("Matrix C = a * B:");
        MatrixFormat.print(c);
        System.out.println();

        final double[] averages = RowAverages.of(c);
        System.out.println("Row averages of matrix C:");
        for (int i = 0; i < averages.length; i++) {
            System.out.printf("Row %d average = %.6f%n", i, averages[i]);
        }
    }
}
