import java.util.Scanner;

public class Question_7_RoadTripFuelEstimator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Distance (km): ");
        double distance = scanner.nextDouble();

        System.out.print("Mileage (km/L): ");
        double mileage = scanner.nextDouble();

        System.out.print("Petrol Price (Rs/L): ");
        double petrolPrice = scanner.nextDouble();

        System.out.print("Friends: ");
        int friends = scanner.nextInt();

        double fuelNeeded = distance / mileage;
        double totalFuelCost = fuelNeeded * petrolPrice;
        double sharePerHead = totalFuelCost / friends;

        System.out.printf("Fuel Needed: %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalFuelCost);
        System.out.printf("Share Per Head: Rs %.2f%n", sharePerHead);

        scanner.close();
    }
}