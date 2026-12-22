import java.util.Scanner;

public class Question_4_DiagonalSumChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter grid size (n): ");
        int n = scanner.nextInt();

        int[][] grid = new int[n][n];

        System.out.println("Enter " + (n * n) + " elements row by row:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = scanner.nextInt();
            }
        }

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {
            primarySum += grid[i][i];
            secondarySum += grid[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal: " + primarySum);
        System.out.println("Secondary Diagonal: " + secondarySum);

        scanner.close();
    }
}