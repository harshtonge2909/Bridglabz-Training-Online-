import java.util.Scanner;

public class Level1_Q5_MultiplicationTable6To9 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int startMultiplier = 6;
        int endMultiplier = 9;
        int[] multiplicationResult = new int[endMultiplier - startMultiplier + 1];

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationResult[i] = number * multiplier;
        }

        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }

        input.close();
    }
}
