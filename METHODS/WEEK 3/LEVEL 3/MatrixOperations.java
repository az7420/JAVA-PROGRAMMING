import java.util.Random;
import java.util.Scanner;

public class MatrixOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        System.out.println("Matrix Operations Program");
        System.out.println("=========================");
        
        // Create random matrices
        System.out.print("Enter rows for Matrix A: ");
        int rowsA = scanner.nextInt();
        System.out.print("Enter columns for Matrix A: ");
        int colsA = scanner.nextInt();
        double[][] matrixA = createRandomMatrix(rowsA, colsA);
        
        System.out.print("\nEnter rows for Matrix B: ");
        int rowsB = scanner.nextInt();
        System.out.print("Enter columns for Matrix B: ");
        int colsB = scanner.nextInt();
        double[][] matrixB = createRandomMatrix(rowsB, colsB);
        
        // Display matrices
        System.out.println("\nMatrix A:");
        displayMatrix(matrixA);
        System.out.println("\nMatrix B:");
        displayMatrix(matrixB);
        
        // Matrix addition
        if (rowsA == rowsB && colsA == colsB) {
            System.out.println("\nMatrix A + B:");
            displayMatrix(addMatrices(matrixA, matrixB));
        } else {
            System.out.println("\nCannot add matrices - dimensions don't match");
        }
        
        // Matrix subtraction
        if (rowsA == rowsB && colsA == colsB) {
            System.out.println("\nMatrix A - B:");
            displayMatrix(subtractMatrices(matrixA, matrixB));
        } else {
            System.out.println("\nCannot subtract matrices - dimensions don't match");
        }
        
        // Matrix multiplication
        if (colsA == rowsB) {
            System.out.println("\nMatrix A * B:");
            displayMatrix(multiplyMatrices(matrixA, matrixB));
        } else {
            System.out.println("\nCannot multiply matrices - columns of A must match rows of B");
        }
        
        // Matrix transpose
        System.out.println("\nTranspose of Matrix A:");
        displayMatrix(transposeMatrix(matrixA));
        
        // Determinant and inverse (for square matrices)
        if (rowsA == colsA) {
            if (rowsA == 2) {
                System.out.println("\nDeterminant of Matrix A (2x2): " + determinant2x2(matrixA));
                System.out.println("Inverse of Matrix A (2x2):");
                displayMatrix(inverse2x2(matrixA));
            } else if (rowsA == 3) {
                System.out.println("\nDeterminant of Matrix A (3x3): " + determinant3x3(matrixA));
                System.out.println("Inverse of Matrix A (3x3):");
                displayMatrix(inverse3x3(matrixA));
            } else {
                System.out.println("\nDeterminant and inverse only supported for 2x2 and 3x3 matrices");
            }
        } else {
            System.out.println("\nMatrix A is not square - cannot calculate determinant or inverse");
        }
        
        scanner.close();
    }
    
    // Create a random matrix with values between 0 and 9
    public static double[][] createRandomMatrix(int rows, int cols) {
        Random random = new Random();
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(10); // Values 0-9
            }
        }
        return matrix;
    }
    
    // Display a matrix
    public static void displayMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double num : row) {
                System.out.printf("%6.2f", num);
            }
            System.out.println();
        }
    }
    
    // Matrix addition
    public static double[][] addMatrices(double[][] a, double[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }
    
    // Matrix subtraction
    public static double[][] subtractMatrices(double[][] a, double[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }
        return result;
    }
    
    // Matrix multiplication
    public static double[][] multiplyMatrices(double[][] a, double[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        double[][] result = new double[rowsA][colsB];
        
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }
    
    // Matrix transpose
    public static double[][] transposeMatrix(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] result = new double[cols][rows];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];
            }
        }
        return result;
    }
    
    // Determinant of 2x2 matrix
    public static double determinant2x2(double[][] matrix) {
        return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
    }
    
    // Determinant of 3x3 matrix
    public static double determinant3x3(double[][] matrix) {
        return matrix[0][0] * (matrix[1][1] * matrix[2][2] - matrix[1][2] * matrix[2][1]) -
               matrix[0][1] * (matrix[1][0] * matrix[2][2] - matrix[1][2] * matrix[2][0]) +
               matrix[0][2] * (matrix[1][0] * matrix[2][1] - matrix[1][1] * matrix[2][0]);
    }
    
    // Inverse of 2x2 matrix
    public static double[][] inverse2x2(double[][] matrix) {
        double det = determinant2x2(matrix);
        if (det == 0) {
            System.out.println("Matrix is singular - no inverse exists");
            return null;
        }
        
        double[][] inverse = new double[2][2];
        inverse[0][0] = matrix[1][1] / det;
        inverse[0][1] = -matrix[0][1] / det;
        inverse[1][0] = -matrix[1][0] / det;
        inverse[1][1] = matrix[0][0] / det;
        
        return inverse;
    }
    
    // Inverse of 3x3 matrix
    public static double[][] inverse3x3(double[][] matrix) {
        double det = determinant3x3(matrix);
        if (det == 0) {
            System.out.println("Matrix is singular - no inverse exists");
            return null;
        }
        
        double[][] inverse = new double[3][3];
        
        // Calculate adjugate matrix
        inverse[0][0] = (matrix[1][1] * matrix[2][2] - matrix[1][2] * matrix[2][1]) / det;
        inverse[0][1] = (matrix[0][2] * matrix[2][1] - matrix[0][1] * matrix[2][2]) / det;
        inverse[0][2] = (matrix[0][1] * matrix[1][2] - matrix[0][2] * matrix[1][1]) / det;
        
        inverse[1][0] = (matrix[1][2] * matrix[2][0] - matrix[1][0] * matrix[2][2]) / det;
        inverse[1][1] = (matrix[0][0] * matrix[2][2] - matrix[0][2] * matrix[2][0]) / det;
        inverse[1][2] = (matrix[0][2] * matrix[1][0] - matrix[0][0] * matrix[1][2]) / det;
        
        inverse[2][0] = (matrix[1][0] * matrix[2][1] - matrix[1][1] * matrix[2][0]) / det;
        inverse[2][1] = (matrix[0][1] * matrix[2][0] - matrix[0][0] * matrix[2][1]) / det;
        inverse[2][2] = (matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0]) / det;
        
        return transposeMatrix(inverse); // Transpose of adjugate is the inverse
    }
}