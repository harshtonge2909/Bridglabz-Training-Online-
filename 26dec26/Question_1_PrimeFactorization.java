import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Question_1_PrimeFactorization {

    public static List<Integer> getPrimeFactors(int n) {
        List<Integer> factors = new ArrayList<>();
        int temp = n;
        for (int d = 2; d * d <= temp; d++) {
            while (temp % d == 0) {
                factors.add(d);
                temp /= d;
            }
        }
        if (temp > 1) {
            factors.add(temp);
        }
        return factors;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Number: ");
        int number = scanner.nextInt();
        List<Integer> factors = getPrimeFactors(number);
        System.out.println("Prime Factors of " + number + ": " + factors);
        scanner.close();
    }
}