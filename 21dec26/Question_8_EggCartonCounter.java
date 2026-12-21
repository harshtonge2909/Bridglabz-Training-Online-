import java.util.Scanner;

public class Question_8_EggCartonCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int TRAY_SIZE = 12;

        System.out.print("Total Eggs Collected: ");
        int totalEggs = scanner.nextInt();

        int fullTrays = totalEggs / TRAY_SIZE;
        int leftoverEggs = totalEggs % TRAY_SIZE;

        System.out.println("Total Eggs: " + totalEggs);
        System.out.println("Full Trays(12): " + fullTrays);
        System.out.println("Leftover Eggs: " + leftoverEggs);

        scanner.close();
    }
}