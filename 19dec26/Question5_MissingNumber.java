public class Question5_MissingNumber {

    public static void main(String[] args) {
        int[] scannedSeals = {1, 2, 4, 5, 6};

        int totalSeals = scannedSeals.length + 1;
        int expectedSum = totalSeals * (totalSeals + 1) / 2;

        int actualSum = 0;
        for (int seal : scannedSeals) {
            actualSum += seal;
        }

        int missingSeal = expectedSum - actualSum;
        System.out.println("Missing Seal Number: " + missingSeal);
    }
}
