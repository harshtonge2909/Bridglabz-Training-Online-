import java.util.Scanner;

public class Question_3_HollowDiamondPattern {

    public static void printRow(int halfHeight, int row) {
        for (int s = 1; s <= halfHeight - row; s++) {
            System.out.print(" ");
        }

        int width = 2 * row - 1;
        for (int c = 1; c <= width; c++) {
            if (c == 1 || c == width) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }

        System.out.println();
    }

    public static void printHollowDiamond(int halfHeight) {
        for (int r = 1; r <= halfHeight; r++) {
            printRow(halfHeight, r);
        }
        for (int r = halfHeight - 1; r >= 1; r--) {
            printRow(halfHeight, r);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Half Height: ");
        int halfHeight = scanner.nextInt();

        printHollowDiamond(halfHeight);

        scanner.close();
    }
}
