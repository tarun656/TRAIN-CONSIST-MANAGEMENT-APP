
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class  TrainConsistManagementApp{

    // Inner Bogie class to model passenger bogies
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
        System.out.println(" UC7 - Sort Bogies by Capacity (Comparator) ");
        System.out.println("========================================\n");

        // Create list of passenger bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("B1", 72));
        bogies.add(new Bogie("B2", 64));
        bogies.add(new Bogie("B3", 80));
        bogies.add(new Bogie("B4", 60));

        System.out.println("Before Sorting:");
        System.out.println(bogies);

        // ---- SORT using Comparator (ascending order of capacity) ----
        Collections.sort(bogies, new Comparator<Bogie>() {
            @Override
            public int compare(Bogie b1, Bogie b2) {
                return b1.capacity - b2.capacity;
            }
        });

        System.out.println("\nAfter Sorting (Ascending Capacity):");
        System.out.println(bogies);

        // ---- SORT in descending order ----
        Collections.sort(bogies, (b1, b2) -> b2.capacity - b1.capacity);

        System.out.println("\nAfter Sorting (Descending Capacity):");
        System.out.println(bogies);
    }
}