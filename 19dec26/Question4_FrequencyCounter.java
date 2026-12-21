public class Question4_FrequencyCounter {

    public static void main(String[] args) {
        int[] jerseyTags = {3, 1, 3, 2, 1, 3, 4};

        boolean[] visited = new boolean[jerseyTags.length];

        for (int i = 0; i < jerseyTags.length; i++) {
            if (visited[i]) {
                continue;
            }

            int currentTag = jerseyTags[i];
            int count = 1;
            visited[i] = true;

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
