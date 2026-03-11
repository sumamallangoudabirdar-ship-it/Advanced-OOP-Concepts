package products;

/**
 * Clothing product class with specific attributes like size and color
 */
public class ClothingProduct extends Product {
    private String size;
    private String color;
    private String material;

    public ClothingProduct(String name, double price, String description, 
                          int stockQuantity, String size, String color, String material) {
        super(name, price, description, stockQuantity);
        this.size = size;
        this.color = color;
        this.material = material;
    }

    // Getters
    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

    // Setters
    public void setSize(String size) {
        this.size = size;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String getProductType() {
        return "Clothing";
    }

    @Override
    public String toString() {
        return String.format("%s: %s [ID: %s] - $%.2f | Stock: %d | Size: %s, Color: %s, Material: %s",
                getProductType(), name, id, price, stockQuantity, size, color, material);
    }
}

