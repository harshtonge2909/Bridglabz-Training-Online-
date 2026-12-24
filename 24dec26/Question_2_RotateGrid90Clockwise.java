import java.util.Arrays;
import java.util.Scanner;

public class Question_2_RotateGrid90Clockwise {

    public static void rotate90Clockwise(int[][] grid) {
        int n = grid.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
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

        rotate90Clockwise(grid);

        System.out.println("Rotated 90 Clockwise:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }

        scanner.close();
    }
}