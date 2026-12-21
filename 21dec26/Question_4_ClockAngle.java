import java.util.Scanner;

public class Question_4_ClockAngle {

    public static double findClockAngle(int hour, int minute) {
        double minuteAngle = minute * 6.0;
        double hourAngle = (hour % 12) * 30.0 + (minute * 0.5);
        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360.0 - angle;
        }

        return angle;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Time: ");
        String timeInput = scanner.nextLine().trim();

        String[] parts = timeInput.split(":");
        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);

        double result = findClockAngle(h, m);

        System.out.printf("Smaller Hand Angle at %s -> %.1f degrees%n", timeInput, result);

        scanner.close();
    }
}