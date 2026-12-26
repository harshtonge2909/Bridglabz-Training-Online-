import java.util.Scanner;

public class Question_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many crates: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int total = 0;
        System.out.println("Enter crate weights:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            total = total + a[i];
        }

        int left = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int right = total - left - a[i];
            if (left == right) {
                System.out.println("Balance Point: Slot " + (i + 1) + " (Weight: " + a[i] + ")");
                found = true;
                break;
            }
            left = left + a[i];
        }

        if (!found) {
            System.out.println("No Balance Point");
        }

        sc.close();
    }
}