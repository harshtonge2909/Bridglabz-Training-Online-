import java.util.Arrays;

public class Question_3_CompactZeroStock {

    public static void compactZerosRight(int[] rowCounts) {
        int writePos = 0;

        for (int i = 0; i < rowCounts.length; i++) {
            if (rowCounts[i] != 0) {
                rowCounts[writePos] = rowCounts[i];
                writePos++;
            }
        }

        while (writePos < rowCounts.length) {
            rowCounts[writePos] = 0;
            writePos++;
        }
    }

    public static void main(String[] args) {
        int[] rowCounts = {0, 14, 0, 28, 9, 0, 35};
        compactZerosRight(rowCounts);
        System.out.println("Compacted Row: " + Arrays.toString(rowCounts));
    }
}