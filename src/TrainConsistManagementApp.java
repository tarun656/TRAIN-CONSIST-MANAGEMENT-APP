public class TrainConsistManagementApp {
}
import java.util.Scanner;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println(" UC11 - Validate Input using Regex ");
        System.out.println("========================================\n");

        // ---- ACCEPT INPUT ----
        System.out.print("Enter Train ID (Format: TRN-1234): ");
        String trainId = scanner.nextLine();

        System.out.print("Enter Cargo Code (Format: PET-AB): ");
        String cargoCode = scanner.nextLine();

        // ---- DEFINE REGEX RULES ----
        String trainRegex = "TRN-\\d{4}";     // TRN-1234
        String cargoRegex = "[A-Z]{3}-[A-Z]{2}"; // PET-AB

        // ---- VALIDATE ----
        boolean isTrainValid = trainId.matches(trainRegex);
        boolean isCargoValid = cargoCode.matches(cargoRegex);

        // ---- OUTPUT RESULT ----
        if (isTrainValid) {
            System.out.println("Valid Train ID ✅");
        } else {
            System.out.println("Invalid Train ID ❌");
        }

        if (isCargoValid) {
            System.out.println("Valid Cargo Code ✅");
        } else {
            System.out.println("Invalid Cargo Code ❌");
        }

        scanner.close();
    }
}