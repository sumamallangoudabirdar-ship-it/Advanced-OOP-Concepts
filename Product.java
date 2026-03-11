package products;

import java.util.UUID;

/**
 * Abstract product class representing a generic product in the e-commerce system
 */
public abstract class Product {
    protected String id;
    protected String name;
    protected double price;
    protected String description;
    protected int stockQuantity;

    public Product(String name, double price, String description, int stockQuantity) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.price = price;
        this.description = description;
        this.stockQuantity = stockQuantity;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    /**
     * Check if product is in stock
     */
    public boolean isInStock() {
        return stockQuantity > 0;
    }

    /**
     * Reduce stock by given quantity
     */
    public boolean reduceStock(int quantity) {
        if (stockQuantity >= quantity) {
            stockQuantity -= quantity;
            return true;
        }
        return false;
    }

    /**
     * Abstract method to get product type
     */
    public abstract String getProductType();

    @Override
    public String toString() {
        return String.format("%s [ID: %s] - $%.2f | Stock: %d | %s",
                getProductType(), id, price, stockQuantity, description);
    }
}

