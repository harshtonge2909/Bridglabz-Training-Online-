import java.util.Scanner;

public class Question_4_SmartThermostatSelector {

    public static void selectMode(char season, double temp) {
        char s = Character.toUpperCase(season);
        String seasonName;
        String mode;

        if (s == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
        } else if (s == 'W') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
            } else if (temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
        } else {
            System.out.println("Invalid season input. Use 'S' or 'W'.");
            return;
        }

        System.out.printf("Season: %s | Temp: %.0f C -> Mode: %s%n", seasonName, temp, mode);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Season (S/W): ");
        char season = scanner.next().charAt(0);

        System.out.print("Room Temp (C): ");
        double temp = scanner.nextDouble();

        selectMode(season, temp);

        scanner.close();
    }
}