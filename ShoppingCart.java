package cart;

import products.Product;
import java.util.ArrayList;
import java.util.List;

/**
 * Shopping cart class managing items in the cart
 */
public class ShoppingCart {
    private List<CartItem> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    // Getter
    public List<CartItem> getItems() {
        return items;
    }

    /**
     * Add a product to the cart
     */
    public void addItem(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }
        
        if (!product.isInStock()) {
            System.out.println("Product is out of stock: " + product.getName());
            return;
        }

        // Check if requested quantity exceeds available stock
        int currentQtyInCart = 0;
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                currentQtyInCart = item.getQuantity();
                break;
            }
        }
        
        if (currentQtyInCart + quantity > product.getStockQuantity()) {
            System.out.println("Not enough stock available. Available: " + 
                (product.getStockQuantity() - currentQtyInCart));
            return;
        }

        // Check if product already exists in cart
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.increaseQuantity(quantity);
                System.out.println("Updated quantity for: " + product.getName());
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println("Added to cart: " + product.getName() + " x" + quantity);
    }

    /**
     * Remove a product from the cart
     */
    public boolean removeItem(String productId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProduct().getId().equals(productId)) {
                String productName = items.get(i).getProduct().getName();
                items.remove(i);
                System.out.println("Removed from cart: " + productName);
                return true;
            }
        }
        System.out.println("Product not found in cart.");
        return false;
    }

    /**
     * Update quantity of a product in the cart
     */
    public boolean updateQuantity(String productId, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return false;
        }

        for (CartItem item : items) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(quantity);
                System.out.println("Updated quantity for: " + item.getProduct().getName());
                return true;
            }
        }
        System.out.println("Product not found in cart.");
        return false;
    }

    /**
     * Calculate total price of all items in cart
     */
    public double getTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    /**
     * Get total number of items in cart
     */
    public int getItemCount() {
        int count = 0;
        for (CartItem item : items) {
            count += item.getQuantity();
        }
        return count;
    }

    /**
     * Clear all items from cart
     */
    public void clear() {
        items.clear();
        System.out.println("Cart cleared.");
    }

    /**
     * Display cart contents
     */
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n========== SHOPPING CART ==========");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("-----------------------------------");
        System.out.printf("Total: $%.2f\n", getTotal());
        System.out.printf("Total Items: %d\n", getItemCount());
        System.out.println("===================================\n");
    }

    /**
     * Check if cart is empty
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }
}

