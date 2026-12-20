public class Question3_StudentMarks {

    public static void main(String[] args) {
        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int numStudents = marks.length;
        int numSubjects = marks[0].length;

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
