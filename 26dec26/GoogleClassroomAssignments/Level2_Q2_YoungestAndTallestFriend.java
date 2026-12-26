import java.util.Scanner;

public class Level2_Q2_YoungestAndTallestFriend {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            int age = input.nextInt();
            System.out.print("Enter height of " + names[i] + ": ");
            double height = input.nextDouble();

            if (age < 0 || height <= 0) {
                System.err.println("Invalid input. Age must be >= 0 and height must be > 0.");
                i--;
                continue;
            }

            ages[i] = age;
            heights[i] = height;
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest friend: " + names[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend : " + names[tallestIndex] + " (Height: " + heights[tallestIndex] + ")");
        input.close();
    }
}
