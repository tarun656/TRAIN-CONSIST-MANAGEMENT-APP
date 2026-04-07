public class TrainConsistManagementApp  {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC20 - Fail-Fast Validation ");
        System.out.println("========================================\n");

        // Create bogie array (empty train scenario)
        String[] bogieIds = {};

        // Search key
        String searchId = "BG101";

        // ---- FAIL-FAST VALIDATION ----
        if (bogieIds.length == 0) {
            System.out.println("❌ No bogies available in the train!");
            System.out.println("Search cannot be performed.");
            return; // stop execution early
        }

        // ---- SEARCH LOGIC ----
        boolean found = false;

        for (String id : bogieIds) {
            if (id.equals(searchId)) {
                found = true;
                break;
            }
        }

        // Display result
        if (found) {
            System.out.println("Bogie ID " + searchId + " found ✅");
        } else {
            System.out.println("Bogie ID " + searchId + " not found ❌");
        }

        System.out.println("\nUC20 execution completed...");
    }
}