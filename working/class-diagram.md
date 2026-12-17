classDiagram
    class Item {
        -final String sku
        +Item(String sku)
        +getSku() String
    }

    class StockMovement {
        -final String movementId
        -final String sku
        -final String direction
        -final int quantity
        -final String warehouse
        +StockMovement(String movementId, String sku, String direction, int quantity, String warehouse)
        +getMovementId() String
        +getSku() String
        +getDirection() String
        +getQuantity() int
        +getWarehouse() String
    }

    Item "1" --> "0..*" StockMovement : tracks sku
