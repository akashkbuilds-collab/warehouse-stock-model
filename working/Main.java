public class Main {
    public static void main(String[] args) {
        // Test 1 (T01): Normal valid movement
        StockMovement validMove = new StockMovement("MOVEMENT-0001", "SKU-001", "in", 11, "WH-B");
        System.out.println("T01 Passed: Created " + validMove.getMovementId() + " with qty " + validMove.getQuantity());

        // Test 2 (T02): Missing / empty movementId
        try {
            new StockMovement("", "SKU-001", "in", 5, "WH-A");
            System.out.println("T02 Failed: Should have thrown an error");
        } catch (IllegalArgumentException e) {
            System.out.println("T02 Passed: Rejected empty ID -> " + e.getMessage());
        }

        // Test 3 (T03): Constraint violation (quantity <= 0)
        try {
            new StockMovement("MOVEMENT-9999", "SKU-001", "in", -4, "WH-A");
            System.out.println("T03 Failed: Should have thrown an error");
        } catch (IllegalArgumentException e) {
            System.out.println("T03 Passed: Rejected negative quantity -> " + e.getMessage());
        }
    }
}