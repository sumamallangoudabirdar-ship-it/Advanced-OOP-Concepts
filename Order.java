package orders;

import cart.CartItem;
import cart.ShoppingCart;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Order class representing a completed order
 */
public class Order {
    public enum OrderStatus {
        PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED
    }

    private String orderId;
    private List<CartItem> items;
    private double totalAmount;
    private OrderStatus status;
    private Date orderDate;
    private String customerName;
    private String shippingAddress;

    public Order(ShoppingCart cart, String customerName, String shippingAddress) {
        this.orderId = UUID.randomUUID().toString();
        // Create a defensive copy to preserve order items after cart is cleared
        this.items = new ArrayList<>(cart.getItems());
        this.totalAmount = cart.getTotal();
        this.status = OrderStatus.PENDING;
        this.orderDate = new Date();
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
    }

    // Getters
    public String getOrderId() {
        return orderId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    // Setters
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    /**
     * Update order status
     */
    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        System.out.println("Order " + orderId + " status updated to: " + newStatus);
    }

    /**
     * Cancel the order
     */
    public void cancel() {
        if (status == OrderStatus.SHIPPED || status == OrderStatus.DELIVERED) {
            System.out.println("Cannot cancel order that has been shipped or delivered.");
            return;
        }
        this.status = OrderStatus.CANCELLED;
        System.out.println("Order " + orderId + " has been cancelled.");
    }

    /**
     * Display order details
     */
    public void displayOrder() {
        System.out.println("\n========== ORDER DETAILS ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Date: " + orderDate);
        System.out.println("Customer: " + customerName);
        System.out.println("Shipping Address: " + shippingAddress);
        System.out.println("Status: " + status);
        System.out.println("-----------------------------------");
        System.out.println("Items:");
        for (CartItem item : items) {
            System.out.println("  - " + item);
        }
        System.out.println("-----------------------------------");
        System.out.printf("Total Amount: $%.2f\n", totalAmount);
        System.out.println("===================================\n");
    }

    @Override
    public String toString() {
        return String.format("Order #%s | %s | $%.2f | Status: %s",
                orderId, orderDate, totalAmount, status);
    }
}

