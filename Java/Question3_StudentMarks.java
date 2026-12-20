/**
 * Question 3: Student Subject Marks 3x3 Group-Average Grid
 *
 * Computes and prints both per-student (row) averages and per-subject (column)
 * averages across a 3-by-3 marks table.
 */
public class Question3_StudentMarks {

    public static void main(String[] args) {
        // Rows represent students (S1, S2, S3); columns represent subjects (Math, Science, English)
        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int numStudents = marks.length;
        int numSubjects = marks[0].length;

        // Calculate and display row averages (per student)
        for (int student = 0; student < numStudents; student++) {
            int studentTotal = 0;
            for (int subject = 0; subject < numSubjects; subject++) {
                studentTotal += marks[student][subject];
            }

            double studentAverage = (double) studentTotal / numSubjects;
            if (student > 0) {
                System.out.print(" | ");
            }
            System.out.printf("Student %d Avg: %.2f", student + 1, studentAverage);
        }
        System.out.println();

        // Calculate and display column averages (per subject)
        for (int subject = 0; subject < numSubjects; subject++) {
            int subjectTotal = 0;
            for (int student = 0; student < numStudents; student++) {
                subjectTotal += marks[student][subject];
            }

            double subjectAverage = (double) subjectTotal / numStudents;
            if (subject > 0) {
                System.out.print(" | ");
            }
            System.out.printf("Subject %d Avg: %.2f", subject + 1, subjectAverage);
        }
        System.out.println();
    }
}
