import java.util.ArrayList;
import java.util.List;

public class  TrainConsistManagementApp  {

    // ---- CUSTOM RUNTIME EXCEPTION ----
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    // ---- Goods Bogie model ----
    static class GoodsBogie {
        String shape;
        String cargo;

        GoodsBogie(String shape) {
            this.shape = shape;
        }

        // Assign cargo with safety validation
        void assignCargo(String cargo) {

            // Rule: Rectangular bogie cannot carry petroleum
            if (shape.equalsIgnoreCase("Rectangular") && cargo.equalsIgnoreCase("Petroleum")) {
                throw new CargoSafetyException("Rectangular bogie cannot carry petroleum!");
            }

            this.cargo = cargo;
        }

        @Override
        public String toString() {
            return shape + " -> " + cargo;
        }
    }

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" UC15 - Cargo Safety Validation (Runtime Exception) ");
        System.out.println("========================================\n");

        List<GoodsBogie> bogies = new ArrayList<>();

        try {
            GoodsBogie b1 = new GoodsBogie("Rectangular");
            b1.assignCargo("Coal");

            GoodsBogie b2 = new GoodsBogie("Cylindrical");
            b2.assignCargo("Petroleum");

            GoodsBogie b3 = new GoodsBogie("Rectangular");
            b3.assignCargo("Petroleum"); // ❌ will throw exception

            bogies.add(b1);
            bogies.add(b2);
            bogies.add(b3);

        } catch (CargoSafetyException e) {
            System.out.println("❌ Safety Exception: " + e.getMessage());
        }

        // Display safe bogies
        System.out.println("\nSafe Bogies:");
        for (GoodsBogie g : bogies) {
            System.out.println(g);
        }
    }
}