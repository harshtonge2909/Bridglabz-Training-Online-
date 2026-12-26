import java.util.Scanner;

public class Level1_Q1_StudentVoteCheck {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int studentCount = 10;
        int votingAge = 18;
        int[] ages = new int[studentCount];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];
            if (age < 0) {
                System.out.println("Invalid age: " + age);
            } else if (age >= votingAge) {
                System.out.println("The student with the age " + age + " can vote.");
            } else {
                System.out.println("The student with the age " + age + " cannot vote.");
            }
        }

        input.close();
    }
}
