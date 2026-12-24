import java.util.Scanner;

public class Question_4_PascalTriangleBuilder {

    public static void printPascalTriangle(int rows) {
        int[][] triangle = new int[rows][];

        for (int r = 0; r < rows; r++) {
            triangle[r] = new int[r + 1];
            triangle[r][0] = 1;
            triangle[r][r] = 1;

            for (int c = 1; c < r; c++) {
                triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
            }

            for (int c = 0; c <= r; c++) {
                if (c > 0) {
                    System.out.print(" ");
                }
                System.out.print(triangle[r][c]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Rows: ");
        int rows = scanner.nextInt();

        printPascalTriangle(rows);

        scanner.close();
    }
}
