import java.util.Scanner;

public class MatrixComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = 3, cols = 3;
        int[][] matrix1 = new int[rows][cols];
        int[][] matrix2 = new int[rows][cols];

        // Input for matrix 1
        System.out.println("Enter 9 integers for matrix 1:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }

        // Input for matrix 2
        System.out.println("Enter 9 integers for matrix 2:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix2[i][j] = scanner.nextInt();
            }
        }

        // Compare matrices
        boolean areSame = true;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix1[i][j] != matrix2[i][j]) {
                    System.out.println("Matrices differ at index (" + i + "," + j + ")");
                    areSame = false;
                }
            }
        }

        if (areSame) {
            System.out.println("Both matrices are exactly the same.");
        }
    }
}