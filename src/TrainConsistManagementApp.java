
import java.util.Arrays;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC19 - Binary Search for Bogie ID ");
        System.out.println("========================================\n");

        // Create array of bogie IDs
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Ensure array is sorted (precondition for binary search)
        Arrays.sort(bogieIds);

        // Search key
        String key = "BG309";

        // Display sorted bogies
        System.out.println("Sorted Bogie IDs:");
        for (String id : bogieIds) {
            System.out.print(id + " ");
        }

        // ---- BINARY SEARCH ----
        int index = Arrays.binarySearch(bogieIds, key);

        // Display result
        if (index >= 0) {
            System.out.println("\n\nBogie ID " + key + " found at index " + index + " ✅");
        } else {
            System.out.println("\n\nBogie ID " + key + " not found ❌");
        }
    }
}