import java.util.Scanner;

public class Question_6_UniversityStandingConverter {

    public static void evaluateStanding(double m1, double m2, double m3) {
        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40 || score < 4.0) {
            standing = "Fail";
        } else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n", percentage, score, standing);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Mark 1: ");
        double m1 = scanner.nextDouble();

        System.out.print("Enter Mark 2: ");
        double m2 = scanner.nextDouble();

        System.out.print("Enter Mark 3: ");
        double m3 = scanner.nextDouble();

        evaluateStanding(m1, m2, m3);

        scanner.close();
    }
}