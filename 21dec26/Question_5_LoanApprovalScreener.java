import java.util.Scanner;

public class Question_5_LoanApprovalScreener {

    public static String evaluateLoan(int creditScore, double annualIncome, double debtRatio) {
        if (creditScore < 600) {
            return "Rejected";
        } else if (creditScore >= 750 && debtRatio <= 40.0) {
            return "Approved (Prime 9.0%)";
        } else if (creditScore >= 600 && creditScore <= 749 && debtRatio <= 35.0 && annualIncome >= 400000.0) {
            return "Approved (Standard 11.5%)";
        } else {
            return "Manual Review";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Credit Score: ");
        int creditScore = scanner.nextInt();

        System.out.print("Annual Income: ");
        double annualIncome = scanner.nextDouble();

        System.out.print("Debt Ratio (%): ");
        double debtRatio = scanner.nextDouble();

        String decision = evaluateLoan(creditScore, annualIncome, debtRatio);
        System.out.println("Loan Decision: " + decision);

        scanner.close();
    }
}