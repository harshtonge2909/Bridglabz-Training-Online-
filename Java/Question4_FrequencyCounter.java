/**
 * Question 4: Roll Number Batch Frequency Tally Board
 *
 * Counts how many times each distinct jersey tag appears in arrival order
 * without repeating any already-counted jersey number.
 */
public class Question4_FrequencyCounter {

    public static void main(String[] args) {
        // Team jersey tags collected in arrival order
        int[] jerseyTags = {3, 1, 3, 2, 1, 3, 4};

        // Tracks positions that have already been counted
        boolean[] visited = new boolean[jerseyTags.length];

        for (int i = 0; i < jerseyTags.length; i++) {
            // Skip jersey numbers that were already counted earlier
            if (visited[i]) {
                continue;
            }

            int currentTag = jerseyTags[i];
            int count = 1;
            visited[i] = true;

            // Count remaining occurrences and mark those positions as visited
            for (int j = i + 1; j < jerseyTags.length; j++) {
                if (!visited[j] && jerseyTags[j] == currentTag) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(currentTag + " -> " + count + " player(s)");
        }
    }
}
