import java.util.Arrays;
import java.util.Scanner;

public class Question_5_DisplayRackRotateLeft {

    public static int[] rotateLeft(int[] shelf, int k) {
        int n = shelf.length;
        k = k % n;
        int[] rotated = new int[n];

        for (int i = 0; i < n; i++) {
            rotated[i] = shelf[(i + k) % n];
        }

        return rotated;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = scanner.nextInt();

        int[] shelf = new int[n];
        System.out.println("Enter " + n + " items:");
        for (int i = 0; i < n; i++) {
            shelf[i] = scanner.nextInt();
        }

        System.out.print("Rotate Left By (K): ");
        int k = scanner.nextInt();

        int[] updatedShelf = rotateLeft(shelf, k);
        System.out.println("Updated Shelf: " + Arrays.toString(updatedShelf));

        scanner.close();
    }
}