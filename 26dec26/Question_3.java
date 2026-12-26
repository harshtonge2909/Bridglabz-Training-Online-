import java.util.Scanner;

public class Question_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] a = new int[3][3];
        System.out.println("Enter 9 elements row by row:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int target = a[0][0] + a[0][1] + a[0][2];
        boolean magic = true;

        for (int i = 0; i < 3; i++) {
            int rowSum = a[i][0] + a[i][1] + a[i][2];
            if (rowSum != target) {
                magic = false;
                break;
            }
        }

        if (magic) {
            for (int j = 0; j < 3; j++) {
                int colSum = a[0][j] + a[1][j] + a[2][j];
                if (colSum != target) {
                    magic = false;
                    break;
                }
            }
        }

        if (magic) {
            int diag1 = a[0][0] + a[1][1] + a[2][2];
            int diag2 = a[0][2] + a[1][1] + a[2][0];
            if (diag1 != target || diag2 != target) {
                magic = false;
            }
        }

        if (magic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }

        sc.close();
    }
}