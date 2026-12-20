/**
 * Question 5: Parcel Conveyor Missing Sequence Number Spotter
 *
 * Finds the single missing seal number from a consecutive 1..N sequence
 * by subtracting the actual scanned sum from the expected arithmetic sum.
 */
public class Question5_MissingNumber {

    public static void main(String[] args) {
        // Scanned box seals from a consecutive sequence 1..6 with one seal missing
        int[] scannedSeals = {1, 2, 4, 5, 6};

        // Sequence length N is one more than the number of scanned seals
        int totalSeals = scannedSeals.length + 1;
        int expectedSum = totalSeals * (totalSeals + 1) / 2;

        // Calculate actual sum of scanned seals
        int actualSum = 0;
        for (int seal : scannedSeals) {
            actualSum += seal;
        }

        int missingSeal = expectedSum - actualSum;
        System.out.println("Missing Seal Number: " + missingSeal);
    }
}
