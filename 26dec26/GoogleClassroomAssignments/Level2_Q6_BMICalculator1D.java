import java.util.Scanner;

public class Level2_Q6_BMICalculator1D {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Error: Number of persons must be positive.");
            input.close();
            return;
        }

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        for (int i = 0; i < weight.length; i++) {
            System.out.print("Enter weight (kg) of person " + (i + 1) + ": ");
            double w = input.nextDouble();
            System.out.print("Enter height (m) of person " + (i + 1) + ": ");
            double h = input.nextDouble();

            if (w <= 0 || h <= 0) {
                System.err.println("Invalid input. Weight and height must be positive values.");
                i--;
                continue;
            }

            weight[i] = w;
            height[i] = h;
        }

        for (int i = 0; i < bmi.length; i++) {
            bmi[i] = weight[i] / (height[i] * height[i]);
            if (bmi[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < bmi.length; i++) {
            System.out.printf("Person %d -> Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    i + 1, height[i], weight[i], bmi[i], weightStatus[i]);
        }

        input.close();
    }
}
