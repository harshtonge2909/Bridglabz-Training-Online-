public class Question2_TemperatureSensor {

    private static final int GLITCH_THRESHOLD = -10;
    private static final int DANGER_THRESHOLD = 8;

    public static void main(String[] args) {
        int[] readings = {4, -15, 6, 9, 7, 11};
        boolean spikeDetected = false;

        for (int i = 0; i < readings.length; i++) {
            int temperature = readings[i];

            if (temperature < GLITCH_THRESHOLD) {
                System.out.println("Skipped Glitch : " + temperature + " C");
                continue;
            }

            if (temperature > DANGER_THRESHOLD) {
                int readingPosition = i + 1;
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
