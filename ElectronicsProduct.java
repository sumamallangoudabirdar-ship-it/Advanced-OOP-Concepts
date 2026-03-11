package products;

/**
 * Electronics product class with specific attributes like warranty period
 */
public class ElectronicsProduct extends Product {
    private String brand;
    private String model;
    private int warrantyMonths;

    public ElectronicsProduct(String name, double price, String description, 
                             int stockQuantity, String brand, String model, int warrantyMonths) {
        super(name, price, description, stockQuantity);
        this.brand = brand;
        this.model = model;
        this.warrantyMonths = warrantyMonths;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    // Setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getProductType() {
        return "Electronics";
    }

    @Override
    public String toString() {
        return String.format("%s: %s %s [ID: %s] - $%.2f | Stock: %d | Warranty: %d months",
                getProductType(), brand, model, id, price, stockQuantity, warrantyMonths);
    }
}

