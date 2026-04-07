import java.util.Arrays;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC17 - Sort Bogie Names using Arrays.sort() ");
        System.out.println("========================================\n");

        // Create array of bogie names
        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "General", "Second Sitting"};

        // Display original array
        System.out.println("Original Bogie Names:");
        for (String name : bogieNames) {
            System.out.print(name + " | ");
        }

        // ---- SORT USING Arrays.sort() ----
        Arrays.sort(bogieNames);

        // Display sorted result
        System.out.println("\n\nSorted Bogie Names (Alphabetical):");
        for (String name : bogieNames) {
            System.out.print(name + " | ");
        }
    }
}