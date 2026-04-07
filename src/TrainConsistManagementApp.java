import java.util.LinkedList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC4 - Maintain Ordered Bogie Consist ");
        System.out.println("========================================\n");

        // Create a LinkedList
        // LinkedList maintains insertion order and allows fast inserts/removals
        List<String> trainConsist = new LinkedList<>();

        // ---- ADD bogies in sequence ----
        trainConsist.add("B1");
        trainConsist.add("B2");
        trainConsist.add("B3");

        System.out.println("Initial Train: " + trainConsist);

        // ---- INSERT at specific position ----
        trainConsist.add(1, "B1A"); // insert at index 1
        System.out.println("After inserting B1A at position 1: " + trainConsist);

        // ---- REMOVE from front ----
        trainConsist.remove(0);
        System.out.println("After removing front bogie: " + trainConsist);

        // ---- REMOVE from rear ----
        trainConsist.remove(trainConsist.size() - 1);
        System.out.println("After removing rear bogie: " + trainConsist);

        // ---- FINAL STRUCTURE ----
        System.out.println("Final Train Consist: " + trainConsist);
    }
}