import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC5 - Preserve Insertion Order of Bogies ");
        System.out.println("========================================\n");

        // LinkedHashSet preserves order and ensures uniqueness
        Set<String> formation = new LinkedHashSet<>();

        // ---- ADD bogies (including duplicates) ----
        formation.add("B1");
        formation.add("B2");
        formation.add("B3");
        formation.add("B4");

        // Duplicate entries (ignored automatically)
        formation.add("B2");
        formation.add("B3");

        // ---- DISPLAY FINAL TRAIN FORMATION ----
        System.out.println("Train Formation (Ordered & Unique): " + formation);

        // ---- CHECK SIZE ----
        System.out.println("Total Bogies: " + formation.size());

        // ---- CHECK PRESENCE ----
        String check = "B3";
        if (formation.contains(check)) {
            System.out.println(check + " is present in the train.");
        } else {
            System.out.println(check + " is NOT present.");
        }
    }
}