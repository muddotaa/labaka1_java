
import java.util.Locale;
import java.util.Random;

public final class Main {

    private Main() {}

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        try {
            int rows = 4;
            int cols = 3;
            double[][] B = generateRandomIntMatrix(rows, cols, -10, 10);

            validateMatrix(B);
            double[][] C = transpose(B);

            System.out.println("Матриця B:");
            printMatrix(B);

            System.out.println("\nМатриця C = B^T:");
            printMatrix(C);

            double sumOfMaxPerColumn = sumOfColumnMaxima(C);
            System.out.printf("%nСума найбільших елементів кожного стовпця C: %.0f%n", sumOfMaxPerColumn);

        } catch (IllegalArgumentException iae) {
            System.err.println("Помилка: " + iae.getMessage());
        } catch (Exception e) {
            System.err.println("Непередбачена помилка: " + e.getMessage());
        }
    }

    private static double[][] generateRandomIntMatrix(int rows, int cols, int min, int max) {
        Random random = new Random();
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(max - min + 1) + min;
            }
        }
        return matrix;
    }

    private static double[][] transpose(double[][] a) {
        validateMatrix(a);
        double[][] t = new double[a[0].length][a.length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                t[j][i] = a[i][j];
            }
        }
        return t;
    }

    private static double sumOfColumnMaxima(double[][] a) {
        validateMatrix(a);
        double sum = 0.0;
        for (int j = 0; j < a[0].length; j++) {
            double colMax = a[0][j];
            for (int i = 1; i < a.length; i++) {
                if (a[i][j] > colMax) {
                    colMax = a[i][j];
                }
            }
            sum += colMax;
        }
        return sum;
    }

    private static void validateMatrix(double[][] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException("Матриця некоректна або порожня");
        }
        int cols = a[0].length;
        for (double[] row : a) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException("Матриця не прямокутна");
            }
        }
    }

    private static void printMatrix(double[][] a) {
        for (double[] row : a) {
            StringBuilder sb = new StringBuilder();
            for (double v : row) {
                sb.append(String.format("%10.2f", v));
            }
            System.out.println(sb);
        }
    }
}
