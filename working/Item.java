public class Item {
    private final String sku;

    public Item(String sku) {
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU can't be empty");
        }
        this.sku = sku.trim();
    }

    public String getSku() {
        return sku;
    }
}