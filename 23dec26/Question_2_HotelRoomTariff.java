import java.util.Scanner;

public class Question_2_HotelRoomTariff {

    public static void calculateTariff(char roomType, int nights, String peakSeason, String weekend, String breakfast) {
        double baseRate;

        switch (Character.toUpperCase(roomType)) {
            case 'S':
                baseRate = 2500.0;
                break;
            case 'D':
                baseRate = 4000.0;
                break;
            case 'U':
                baseRate = 7000.0;
                break;
            default:
                System.out.println("Invalid room type.");
                return;
        }

        double nightlyRate = baseRate;

        if (peakSeason.equalsIgnoreCase("Yes")) {
            nightlyRate += baseRate * 0.25;
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            nightlyRate += 500.0;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            nightlyRate += 350.0;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Room Type (S/D/U): ");
        char roomType = scanner.next().charAt(0);

        System.out.print("Number of Nights: ");
        int nights = scanner.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        String peakSeason = scanner.next();

        System.out.print("Weekend (Yes/No): ");
        String weekend = scanner.next();

        System.out.print("Breakfast (Yes/No): ");
        String breakfast = scanner.next();

        calculateTariff(roomType, nights, peakSeason, weekend, breakfast);

        scanner.close();
    }
}