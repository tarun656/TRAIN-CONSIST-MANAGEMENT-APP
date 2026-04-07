
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class  TrainConsistManagementApp {

    // Reusing Bogie model
    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (" + capacity + ")";
        }
    }

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC8 - Filter Passenger Bogies Using Streams ");
        System.out.println("========================================\n");

        // Create list of passenger bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("B1", 72));
        bogies.add(new Bogie("B2", 64));
        bogies.add(new Bogie("B3", 80));
        bogies.add(new Bogie("B4", 60));

        System.out.println("All Bogies:");
        System.out.println(bogies);

        // ---- FILTER bogies with capacity > 65 ----
        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 65)
                .collect(Collectors.toList());

        System.out.println("\nBogies with capacity > 65:");
        System.out.println(filteredBogies);

        // ---- MAP example (only names) ----
        List<String> bogieNames = bogies.stream()
                .map(b -> b.name)
                .collect(Collectors.toList());

        System.out.println("\nBogie Names:");
        System.out.println(bogieNames);
    }
}