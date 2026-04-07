import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC2 - Add Passenger Bogies to Train ");
        System.out.println("========================================\n");

        // Create an ArrayList to hold passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // ---- CREATE (Add bogies) ----
        passengerBogies.add("B1");
        passengerBogies.add("B2");
        passengerBogies.add("B3");

        System.out.println("Bogies after addition: " + passengerBogies);

        // ---- READ (Check availability) ----
        String checkBogie = "B2";
        if (passengerBogies.contains(checkBogie)) {
            System.out.println(checkBogie + " is available in the train.");
        } else {
            System.out.println(checkBogie + " is NOT available.");
        }

        // ---- DELETE (Remove bogie) ----
        passengerBogies.remove("B1");
        System.out.println("Bogies after removal: " + passengerBogies);

        // ---- FINAL CONSIST ----
        System.out.println("Final Train Consist: " + passengerBogies);
    }
}
