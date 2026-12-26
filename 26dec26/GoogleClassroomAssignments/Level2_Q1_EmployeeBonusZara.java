import java.util.Scanner;

public class Level2_Q1_EmployeeBonusZara {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int employeeCount = 10;
        double serviceThreshold = 5.0;
        double highBonusRate = 0.05;
        double standardBonusRate = 0.02;

        double[] salary = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonus = new double[employeeCount];
        double[] newSalary = new double[employeeCount];

        for (int i = 0; i < salary.length; i++) {
            System.out.print("Enter salary of employee " + (i + 1) + ": ");
            double empSalary = input.nextDouble();
            System.out.print("Enter years of service of employee " + (i + 1) + ": ");
            double empYears = input.nextDouble();

            if (empSalary <= 0 || empYears < 0) {
                System.err.println("Invalid input. Salary must be > 0 and years of service must be >= 0.");
                i--;
                continue;
            }

            salary[i] = empSalary;
            yearsOfService[i] = empYears;
        }

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < salary.length; i++) {
            double rate = yearsOfService[i] > serviceThreshold ? highBonusRate : standardBonusRate;
            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.printf("Total Old Salary : %.2f%n", totalOldSalary);
        System.out.printf("Total Bonus      : %.2f%n", totalBonus);
        System.out.printf("Total New Salary : %.2f%n", totalNewSalary);
        input.close();
    }
}
