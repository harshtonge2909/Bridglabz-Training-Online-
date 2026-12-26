import java.util.Arrays;
import java.util.Scanner;

public class Question_2_LongestConsecutiveRun {

    public static int findLongestRun(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Arrays.sort(nums);

        int currentStreak = 1;
        int longestStreak = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] == nums[i - 1] + 1) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }
            if (currentStreak > longestStreak) {
                longestStreak = currentStreak;
            }
        }

        return longestStreak;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of badges: ");
        int n = scanner.nextInt();

        int[] badges = new int[n];
        System.out.println("Enter " + n + " badge numbers:");
        for (int i = 0; i < n; i++) {
            badges[i] = scanner.nextInt();
        }

        int longestRun = findLongestRun(badges);
        System.out.println("Longest Consecutive Run Length: " + longestRun);

        scanner.close();
    }
}
