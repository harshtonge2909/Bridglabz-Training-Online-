import java.util.Scanner;

public class Question_5_BestProfitStreak {

    public static int maxStreakSum(int[] profits) {
        int currentSum = profits[0];
        int bestSum = profits[0];

        for (int i = 1; i < profits.length; i++) {
            currentSum = Math.max(profits[i], currentSum + profits[i]);
            bestSum = Math.max(bestSum, currentSum);
        }

        return bestSum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = scanner.nextInt();

        int[] profits = new int[n];
        System.out.println("Enter " + n + " daily profit/loss values:");
        for (int i = 0; i < n; i++) {
            profits[i] = scanner.nextInt();
        }

        int bestTotal = maxStreakSum(profits);
        System.out.println("Best Unbroken Streak Total: " + bestTotal);

        scanner.close();
    }
}