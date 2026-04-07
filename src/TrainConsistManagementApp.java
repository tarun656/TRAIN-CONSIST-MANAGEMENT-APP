
import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    // Goods Bogie model
    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }

        @Override
        public String toString() {
            return type + " -> " + cargo;
        }
    }

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC12 - Safety Compliance Check for Goods Bogies ");
        System.out.println("========================================\n");

        // Create goods bogie list
        List<GoodsBogie> goodsBogies = new ArrayList<>();

        goodsBogies.add(new GoodsBogie("Closed", "Food"));
        goodsBogies.add(new GoodsBogie("Open", "Coal"));
        goodsBogies.add(new GoodsBogie("Tanker", "Petrol"));
        goodsBogies.add(new GoodsBogie("Closed", "Chemicals"));

        // Display all bogies
        System.out.println("Goods Bogies:");
        for (GoodsBogie g : goodsBogies) {
            System.out.println(g);
        }

        // ---- SAFETY CHECK ----
        System.out.println("\nSafety Compliance Check:");

        for (GoodsBogie g : goodsBogies) {

            // Rule 1: Petrol must be in Tanker
            if (g.cargo.equalsIgnoreCase("Petrol") && !g.type.equalsIgnoreCase("Tanker")) {
                System.out.println("❌ Unsafe: Petrol should be in Tanker -> " + g);
            }

            // Rule 2: Chemicals must be in Closed bogie
            else if (g.cargo.equalsIgnoreCase("Chemicals") && !g.type.equalsIgnoreCase("Closed")) {
                System.out.println("❌ Unsafe: Chemicals should be in Closed bogie -> " + g);
            }

            else {
                System.out.println("✅ Safe: " + g);
            }
        }
    }
}