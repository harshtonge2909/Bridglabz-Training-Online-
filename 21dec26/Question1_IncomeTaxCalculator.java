import java.util.Scanner;

public class Question1_IncomeTaxCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Taxable Income: ");
        double income = sc.nextDouble();

        double originalIncome = income;
        double baseTax = 0;

        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
            income = 1200000;
        }

        if (income > 700000) {
            baseTax += (income - 700000) * 0.10;
            income = 700000;
        }

        if (income > 300000) {
            baseTax += (income - 300000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = originalIncome - totalTax;

        System.out.println("\n----- Income Tax Report -----");
        System.out.printf("Base Tax        : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)       : Rs %.2f%n", cess);
        System.out.printf("Total Tax       : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home   : Rs %.2f%n", netIncome);

        sc.close();
    }
}