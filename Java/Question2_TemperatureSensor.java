/**
 * Question 2: Weekly Temperature Sensor First Danger Spike Halt
 *
 * Monitors cold-storage temperature readings, skips negative glitch values
 * below -10 C, and halts immediately upon the first reading strictly above 8 C.
 */
public class Question2_TemperatureSensor {

    private static final int GLITCH_THRESHOLD = -10;
    private static final int DANGER_THRESHOLD = 8;

    public static void main(String[] args) {
        // Cold-storage temperature readings in degrees Celsius
        int[] readings = {4, -15, 6, 9, 7, 11};
        boolean spikeDetected = false;

        for (int i = 0; i < readings.length; i++) {
            int temperature = readings[i];

            // Ignore sensor glitch values strictly below -10 C
            if (temperature < GLITCH_THRESHOLD) {
                System.out.println("Skipped Glitch : " + temperature + " C");
                continue;
            }

            // Halt immediately on the first reading strictly above 8 C
            if (temperature > DANGER_THRESHOLD) {
                int readingPosition = i + 1; // 1-based position
                System.out.println(
                    "Danger Spike Halted at Reading #" + readingPosition + " (" + temperature + " C)"
                );
                spikeDetected = true;
                break;
            }
        }

        if (!spikeDetected) {
            System.out.println("All Safe");
        }
    }
}
