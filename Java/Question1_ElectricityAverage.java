/**
 * Question 1: Six-Month Electricity Average and Peak-Month Audit
 *
 * Computes the 6-month average electricity consumption, identifies the
 * 1-based month number with the highest usage, and counts how many months
 * strictly exceeded the 6-month average.
 */
public class Question1_ElectricityAverage {

    public static void main(String[] args) {
        // Monthly electricity units for Months 1 to 6
        int[] monthlyUnits = {180, 220, 195, 310, 275, 200};

        int totalUnits = 0;
        int peakUnits = monthlyUnits[0];
        int peakMonth = 1; // 1-based month number

        // First pass: calculate total units and track the peak usage month
        for (int i = 0; i < monthlyUnits.length; i++) {
            totalUnits += monthlyUnits[i];

            if (monthlyUnits[i] > peakUnits) {
                peakUnits = monthlyUnits[i];
                peakMonth = i + 1;
            }
        }

        double averageUnits = (double) totalUnits / monthlyUnits.length;

        // Second pass: count months strictly above the 6-month average
        int aboveAverageMonths = 0;
        for (int units : monthlyUnits) {
            if (units > averageUnits) {
                aboveAverageMonths++;
            }
        }

        // Print the audit summary in the required format
        System.out.printf("%-18s: %.2f units%n", "6-Month Average", averageUnits);
        System.out.printf("%-18s: Month %d (%d units)%n", "Peak Month", peakMonth, peakUnits);
        System.out.printf("%-18s: %d%n", "Above-Average Mos", aboveAverageMonths);
    }
}
