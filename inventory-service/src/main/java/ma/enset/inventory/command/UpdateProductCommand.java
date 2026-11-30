package ma.enset.inventory.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class UpdateProductCommand {

    @TargetAggregateIdentifier
    private final String productId;

    private final String name;
    private final double price;
    private final int stockQuantity;
    private final String status;

    public UpdateProductCommand(String productId, String name,
                                double price, int stockQuantity,
                                String status) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.status = status;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public String getStatus() { return status; }
}