import java.util.ArrayList;
import java.util.List;

public class Question_2_RangePrimeBadgePrinter {

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int d = 2; d * d <= number; d++) {
            if (number % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int start = 10;
        int end = 30;
        List<Integer> primes = new ArrayList<>();

        for (int num = start; num <= end; num++) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }

        System.out.println("Primes (10-30): " + primes + " | Count: " + primes.size());
    }
}