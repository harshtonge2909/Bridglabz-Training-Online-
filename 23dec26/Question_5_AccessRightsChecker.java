import java.util.Scanner;

public class Question_5_AccessRightsChecker {

    public static void checkPermissions(int code) {
        String canView = (code & 1) != 0 ? "Yes" : "No";
        String canEdit = (code & 2) != 0 ? "Yes" : "No";
        String canDelete = (code & 4) != 0 ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + canView + " | Edit: " + canEdit + " | Delete: " + canDelete);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Permission Code: ");
        int code = scanner.nextInt();

        checkPermissions(code);

        scanner.close();
    }
}