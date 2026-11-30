package ma.enset.inventory.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class CreateProductCommand {

    @TargetAggregateIdentifier
    private final String productId;

    private final String name;
    private final double price;
    private final int stockQuantity;
    private final String status;
    private final Long categoryId;

    public CreateProductCommand(String productId, String name,
                                double price, int stockQuantity,
                                String status, Long categoryId) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.status = status;
        this.categoryId = categoryId;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public String getStatus() { return status; }
    public Long getCategoryId() { return categoryId; }
}