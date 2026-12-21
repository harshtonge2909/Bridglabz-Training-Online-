import java.util.Scanner;

public class Question_6_BakeryReceipt {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double LOAF_PRICE = 40.00;
        final double BUN_PRICE = 15.00;
        final double CARRY_BAG_FEE = 5.00;

        System.out.print("Loaves: ");
        int loaves = scanner.nextInt();

        System.out.print("Butter Buns: ");
        int buns = scanner.nextInt();

        double loafSubtotal = loaves * LOAF_PRICE;
        double bunSubtotal = buns * BUN_PRICE;
        double totalPayable = loafSubtotal + bunSubtotal + CARRY_BAG_FEE;

        System.out.printf("Bread Loaves (%d x Rs %.2f): Rs %.2f%n", loaves, LOAF_PRICE, loafSubtotal);
        System.out.printf("Butter Buns (%d x Rs %.2f): Rs %.2f%n", buns, BUN_PRICE, bunSubtotal);
        System.out.printf("Carry Bag Fee : Rs %.2f%n", CARRY_BAG_FEE);
        System.out.printf("Total Payable : Rs %.2f%n", totalPayable);

        scanner.close();
    }
}