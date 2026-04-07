import java.util.HashMap;
import java.util.Map;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC6 - Map Bogie to Capacity (HashMap) ");
        System.out.println("========================================\n");

        // HashMap stores data in key -> value format
        Map<String, Integer> capacityMap = new HashMap<>();

        // ---- INSERT bogie capacities ----
        capacityMap.put("B1", 72);
        capacityMap.put("B2", 64);
        capacityMap.put("B3", 80);
        capacityMap.put("B4", 60);

        // ---- DISPLAY ALL ENTRIES ----
        System.out.println("Bogie Capacity Details:");
        for (Map.Entry<String, Integer> entry : capacityMap.entrySet()) {
            System.out.println("Bogie: " + entry.getKey() + " | Capacity: " + entry.getValue());
        }

        // ---- ACCESS SPECIFIC BOGIE ----
        String key = "B2";
        if (capacityMap.containsKey(key)) {
            System.out.println("\nCapacity of " + key + ": " + capacityMap.get(key));
        } else {
            System.out.println("\nBogie not found!");
        }

        // ---- REMOVE ENTRY ----
        capacityMap.remove("B4");
        System.out.println("\nAfter removing B4: " + capacityMap);

        // ---- SIZE ----
        System.out.println("Total Bogies: " + capacityMap.size());
    }
}