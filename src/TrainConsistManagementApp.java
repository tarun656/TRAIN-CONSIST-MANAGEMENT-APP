import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC3 - Track Unique Bogie IDs ");
        System.out.println("========================================\n");

        // Create a Set to store unique bogie IDs
        // HashSet stores only unique values
        Set<String> bogies = new HashSet<>();

        // ---- ADD IDs (including duplicates) ----
        bogies.add("BG101");
        bogies.add("BG102");
        bogies.add("BG103");
        bogies.add("BG104");

        // Duplicate entries (will be ignored)
        bogies.add("BG101");
        bogies.add("BG102");

        // ---- DISPLAY UNIQUE BOGIES ----
        System.out.println("Unique Bogie IDs: " + bogies);

        // ---- CHECK SIZE ----
        System.out.println("Total Unique Bogies: " + bogies.size());

        // ---- CHECK SPECIFIC ID ----
        String checkId = "BG103";
        if (bogies.contains(checkId)) {
            System.out.println(checkId + " is present in the train.");
        } else {
            System.out.println(checkId + " is NOT present.");
        }
    }
}