import java.util.Scanner;

public class Question3_NextDayDateCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            daysInMonth[2] = 29;
        }

        day++;

        if (day > daysInMonth[month]) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);

        sc.close();
    }
}