import java.util.Scanner;

public class Level2_Q9_StudentGrades2D {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Error: Number of students must be positive.");
            input.close();
            return;
        }

        int subjectCount = 3;
        double[][] marks = new double[number][subjectCount];
        double[] percentage = new double[number];
        String[] grade = new String[number];
        String[] remarks = new String[number];

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter Physics marks of student " + (i + 1) + ": ");
            double p = input.nextDouble();
            System.out.print("Enter Chemistry marks of student " + (i + 1) + ": ");
            double c = input.nextDouble();
            System.out.print("Enter Maths marks of student " + (i + 1) + ": ");
            double m = input.nextDouble();

            if (p < 0 || c < 0 || m < 0 || p > 100 || c > 100 || m > 100) {
                System.err.println("Invalid marks. Please enter values between 0 and 100.");
                i--;
                continue;
            }

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;
        }

        for (int i = 0; i < marks.length; i++) {
            double total = 0.0;
            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }
            percentage[i] = total / marks[i].length;

            if (percentage[i] >= 80) {
                grade[i] = "A";
                remarks[i] = "Level 4, above agency-normalized standards";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
                remarks[i] = "Level 3, at agency-normalized standards";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
                remarks[i] = "Level 2, below, but approaching agency-normalized standards";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
                remarks[i] = "Level 1, well below agency-normalized standards";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
                remarks[i] = "Level 1-, too below agency-normalized standards";
            } else {
                grade[i] = "R";
                remarks[i] = "Remedial standards";
            }
        }

        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Student %d -> Physics: %.1f | Chemistry: %.1f | Maths: %.1f | Percentage: %.2f%% | Grade: %s (%s)%n",
                    i + 1, marks[i][0], marks[i][1], marks[i][2], percentage[i], grade[i], remarks[i]);
        }

        input.close();
    }
}
