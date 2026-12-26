import java.util.Arrays;
import java.util.Scanner;

public class Question_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] result = new int[2][2];

        System.out.println("Enter 4 elements of Matrix A:");
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                a[r][c] = sc.nextInt();
            }
        }

        System.out.println("Enter 4 elements of Matrix B:");
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                b[r][c] = sc.nextInt();
            }
        }

        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                for (int k = 0; k < 2; k++) {
                    result[r][c] += a[r][k] * b[k][c];
                }
            }
        }

        System.out.println("Product Grid:");
        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }

        sc.close();
    }
}
