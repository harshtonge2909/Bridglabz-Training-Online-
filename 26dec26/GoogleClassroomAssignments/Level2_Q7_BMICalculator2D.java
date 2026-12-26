import java.util.Scanner;

public class Level2_Q7_BMICalculator2D {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Error: Number of persons must be positive.");
            input.close();
            return;
        }

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < personData.length; i++) {
            System.out.print("Enter weight (kg) of person " + (i + 1) + ": ");
            double w = input.nextDouble();
            System.out.print("Enter height (m) of person " + (i + 1) + ": ");
            double h = input.nextDouble();

            if (w <= 0 || h <= 0) {
                System.err.println("Invalid input. Please enter positive values.");
                i--;
                continue;
            }

            personData[i][0] = w;
            personData[i][1] = h;
        }

        for (int i = 0; i < personData.length; i++) {
            double w = personData[i][0];
            double h = personData[i][1];
            double bmi = w / (h * h);
            personData[i][2] = bmi;

            if (bmi < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmi < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < personData.length; i++) {
            System.out.printf("Person %d -> Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    i + 1, personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }

        input.close();
    }
}
