import java.util.Scanner;

public class Question_1_QuadraticRootsFinder {

    public static void findRoots(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Invalid equation: 'a' cannot be 0.");
            return;
        }

        double d = (b * b) - (4 * a * c);

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (d == 0) {
            double root = -b / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", d);
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", d);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter b: ");
        double b = scanner.nextDouble();

        System.out.print("Enter c: ");
        double c = scanner.nextDouble();

        findRoots(a, b, c);

        scanner.close();
    }
}