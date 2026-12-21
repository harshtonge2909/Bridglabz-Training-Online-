import java.util.Scanner;

public class Question9_CelsiusToFahrenheit {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Measured Temperature (C): ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        String status = celsius >= 37.5 ? "Fever Alert" : "Normal Reading";

        System.out.printf("%-10s: %.2f C%n", "Celsius", celsius);
        System.out.printf("%-10s: %.2f F%n", "Fahrenheit", fahrenheit);
        System.out.printf("%-10s: %s%n", "Status", status);

        scanner.close();
    }
}
