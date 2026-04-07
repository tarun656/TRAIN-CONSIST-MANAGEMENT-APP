
import java.util.ArrayList;
import java.util.List;

public class  TrainConsistManagementApp  {

    // Bogie model
    static class Bogie {
        String type;
        int capacity;

        Bogie(String type, int capacity) {
            this.type = type;
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC13 - Performance Comparison (Loops vs Streams) ");
        System.out.println("========================================\n");

        // Create large dataset
        List<Bogie> bogies = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {
            bogies.add(new Bogie("Type" + i, i % 100));
        }

        // ---- USING LOOP ----
        long startLoop = System.nanoTime();

        int totalLoop = 0;
        for (Bogie b : bogies) {
            totalLoop += b.capacity;
        }

        long endLoop = System.nanoTime();

        // ---- USING STREAM ----
        long startStream = System.nanoTime();

        int totalStream = bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);

        long endStream = System.nanoTime();

        // ---- RESULTS ----
        System.out.println("Total (Loop): " + totalLoop);
        System.out.println("Total (Stream): " + totalStream);

        System.out.println("\nLoop Time (ns): " + (endLoop - startLoop));
        System.out.println("Stream Time (ns): " + (endStream - startStream));
    }
}