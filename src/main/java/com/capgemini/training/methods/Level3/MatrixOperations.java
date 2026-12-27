package com.capgemini.training.methods.Level3;

public class MatrixOperations {
    static double[][] createMatrix(int rows, int columns) {
        double[][] matrix = new double[rows][columns];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < columns; j++)
                matrix[i][j] = (int) (Math.random() * 10);
        return matrix;
    }
    static double[][] add(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                result[i][j] = a[i][j] + b[i][j];
        return result;
    }
    static double[][] subtract(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                result[i][j] = a[i][j] - b[i][j];
        return result;
    }
    static double[][] multiply(double[][] a, double[][] b) {
        double[][] result = new double[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b[0].length; j++)
                for (int k = 0; k < b.length; k++)
                    result[i][j] += a[i][k] * b[k][j];
        return result;
    }
    static double[][] transpose(double[][] a) {
        double[][] result = new double[a[0].length][a.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                result[j][i] = a[i][j];
        return result;
    }
    static double determinant2(double[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }
    static double determinant3(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
                - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
                + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }
    // Returns null if the matrix has no inverse
    static double[][] inverse2(double[][] m) {
        double det = determinant2(m);
        if (det == 0) return null;
        return new double[][] {
                {m[1][1] / det, -m[0][1] / det},
                {-m[1][0] / det, m[0][0] / det}
        };
    }
    static double[][] inverse3(double[][] m) {
        double det = determinant3(m);
        if (det == 0) return null;
        double[][] result = new double[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) {
                // cyclic indexes give the signed cofactor directly
                int r1 = (j + 1) % 3, r2 = (j + 2) % 3;
                int c1 = (i + 1) % 3, c2 = (i + 2) % 3;
                result[i][j] = (m[r1][c1] * m[r2][c2] - m[r1][c2] * m[r2][c1]) / det;
            }
        return result;
    }
    static void display(String title, double[][] matrix) {
        System.out.println(title);
        if (matrix == null) {
            System.out.println("No inverse (determinant is 0)");
            return;
        }
        for (double[] row : matrix) {
            for (double value : row) System.out.printf("%9.3f", value);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        double[][] a = createMatrix(3, 3);
        double[][] b = createMatrix(3, 3);
        double[][] c = createMatrix(2, 2);
        display("A", a);
        display("B", b);
        display("A + B", add(a, b));
        display("A - B", subtract(a, b));
        display("A x B", multiply(a, b));
        display("Transpose of A", transpose(a));
        System.out.println("Determinant of A: " + determinant3(a));
        display("Inverse of A", inverse3(a));
        display("C (2x2)", c);
        System.out.println("Determinant of C: " + determinant2(c));
        display("Inverse of C", inverse2(c));
    }
}