import java.util.Scanner;

public class Question_6_CenteredPyramidPattern {

    public static void printPyramid(int rows) {
        for (int r = 1; r <= rows; r++) {
            for (int s = 1; s <= rows - r; s++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= 2 * r - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Height (rows): ");
        int rows = scanner.nextInt();

        printPyramid(rows);

        scanner.close();
    }
}