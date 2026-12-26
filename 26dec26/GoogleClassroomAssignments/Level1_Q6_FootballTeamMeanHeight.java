import java.util.Scanner;

public class Level1_Q6_FootballTeamMeanHeight {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int playerCount = 11;
        double[] heights = new double[playerCount];
        double sum = 0.0;

        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            double height = input.nextDouble();
            if (height <= 0) {
                System.err.println("Invalid height. Please enter a positive value.");
                i--;
                continue;
            }
            heights[i] = height;
        }

        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        double meanHeight = sum / heights.length;
        System.out.printf("Mean height of the football team: %.2f%n", meanHeight);
        input.close();
    }
}
