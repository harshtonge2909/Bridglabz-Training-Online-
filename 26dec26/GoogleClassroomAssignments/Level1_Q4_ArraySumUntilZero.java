import java.util.Scanner;

public class Level1_Q4_ArraySumUntilZero {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int maxSize = 10;
        double[] numbers = new double[maxSize];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == numbers.length) {
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double value = input.nextDouble();
            if (value <= 0) {
                break;
            }
            numbers[index] = value;
            index++;
        }

        System.out.println("Entered numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        System.out.println("Total sum: " + total);
        input.close();
    }
}
