public class StockMovement {
    private final String movementId;
    private final String sku;
    private final String direction;
    private final int quantity;
    private final String warehouse;
    public StockMovement(String movementId, String sku, String direction, int quantity, String warehouse) {
        if (movementId == null || movementId.trim().isEmpty()) {
            throw new IllegalArgumentException("movementId cannot be null or blank.");
        }
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("sku cannot be null or blank.");
        }
        if (warehouse == null || warehouse.trim().isEmpty()) {
            throw new IllegalArgumentException("warehouse cannot be null or blank.");
        }
        if (direction == null || (!direction.equalsIgnoreCase("in") && !direction.equalsIgnoreCase("out"))) {
            throw new IllegalArgumentException("direction must be 'in' or 'out'.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be greater than 0.");
        }
        this.movementId = movementId.trim();
        this.sku = sku.trim();
        this.direction = direction.trim().toLowerCase();
        this.quantity = quantity;
        this.warehouse = warehouse.trim();
    }
    public String getMovementId() {
        return movementId;
    }
    public String getSku() {
        return sku;
    }
    public String getDirection() {
        return direction;
    }
    public int getQuantity() {
        return quantity;
    }
    public String getWarehouse() {
        return warehouse;
    }
}