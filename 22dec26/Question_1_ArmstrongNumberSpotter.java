public class Question_1_ArmstrongNumberSpotter {

    public static String checkArmstrong(int number) {
        int temp = number;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += digit * digit * digit;
            temp /= 10;
        }

        if (sum == number) {
            return "Special Match";
        } else {
            return "Regular";
        }
    }

    public static void main(String[] args) {
        int[] testNumbers = {153, 240, 370};

        for (int num : testNumbers) {
            System.out.println(num + " -> " + checkArmstrong(num));
        }
    }
}