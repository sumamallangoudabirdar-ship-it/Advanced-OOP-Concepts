package cart;

import products.Product;

/**
 * Cart item class representing a product added to the shopping cart
 */
public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getters
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters
    public void setProduct(Product product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Calculate subtotal for this cart item
     */
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    /**
     * Increase quantity by given amount
     */
    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }

    /**
     * Decrease quantity by given amount
     */
    public boolean decreaseQuantity(int amount) {
        if (quantity >= amount) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%s x%d = $%.2f", product.getName(), quantity, getSubtotal());
    }
}

