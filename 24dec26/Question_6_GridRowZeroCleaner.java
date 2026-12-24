import java.util.Arrays;
import java.util.Scanner;

public class Question_6_GridRowZeroCleaner {

    public static void zeroRowsAndColumns(int[][] grid) {
        int n = grid.length;
        boolean[] zeroRow = new boolean[n];
        boolean[] zeroCol = new boolean[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (zeroRow[i] || zeroCol[j]) {
                    grid[i][j] = 0;
                }
            }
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

        zeroRowsAndColumns(grid);

        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }

        scanner.close();
    }
}
