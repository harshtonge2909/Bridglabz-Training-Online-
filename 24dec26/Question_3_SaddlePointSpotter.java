import java.util.Scanner;

public class Question_3_SaddlePointSpotter {

    public static void findSaddlePoint(int[][] grid) {
        int n = grid.length;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int rowMin = grid[i][0];
            int minCol = 0;

            for (int j = 1; j < n; j++) {
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    minCol = j;
                }
            }

            boolean isColMax = true;
            for (int k = 0; k < n; k++) {
                if (grid[k][minCol] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found.");
        }
    }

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

        findSaddlePoint(grid);

        scanner.close();
    }
}