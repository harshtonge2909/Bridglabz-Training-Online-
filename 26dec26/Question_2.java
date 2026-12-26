import java.util.Scanner;

public class Question_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many deposits: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter deposits:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            if (a[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            sum = sum + a[i];
        }
        System.out.println("Audited Valid Total: Rs " + sum);
        sc.close();
    }
}