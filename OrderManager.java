package orders;

import cart.CartItem;
import cart.ShoppingCart;
import java.util.ArrayList;
import java.util.List;
import products.Product;

/**
 * OrderManager class to manage orders in the e-commerce system
 */
public class OrderManager {
    private List<Order> orders;
    private int orderCounter;

    public OrderManager() {
        this.orders = new ArrayList<>();
        this.orderCounter = 0;
    }

    // Getter
    public List<Order> getOrders() {
        return orders;
    }

    /**
     * Create a new order from a shopping cart
     */
    public Order createOrder(ShoppingCart cart, String customerName, String shippingAddress) {
        if (cart.isEmpty()) {
            System.out.println("Cannot create order. Cart is empty.");
            return null;
        }

        // Check and reduce stock for all items
        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            if (!product.reduceStock(item.getQuantity())) {
                System.out.println("Insufficient stock for: " + product.getName());
                return null;
            }
        }

        Order order = new Order(cart, customerName, shippingAddress);
        orders.add(order);
        orderCounter++;
        
        System.out.println("\nOrder created successfully!");
        order.displayOrder();
        
        return order;
    }

    /**
     * Find order by ID
     */
    public Order findOrderById(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        System.out.println("Order not found: " + orderId);
        return null;
    }

    /**
     * Update order status
     */
    public boolean updateOrderStatus(String orderId, Order.OrderStatus newStatus) {
        Order order = findOrderById(orderId);
        if (order != null) {
            order.updateStatus(newStatus);
            return true;
        }
        return false;
    }

    /**
     * Cancel an order
     */
    public boolean cancelOrder(String orderId) {
        Order order = findOrderById(orderId);
        if (order != null) {
            order.cancel();
            return true;
        }
        return false;
    }

    /**
     * Get all orders for a customer
     */
    public List<Order> getOrdersByCustomer(String customerName) {
        List<Order> customerOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomerName().equalsIgnoreCase(customerName)) {
                customerOrders.add(order);
            }
        }
        return customerOrders;
    }

    /**
     * Get all pending orders
     */
    public List<Order> getPendingOrders() {
        List<Order> pendingOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getStatus() == Order.OrderStatus.PENDING) {
                pendingOrders.add(order);
            }
        }
        return pendingOrders;
    }

    /**
     * Display all orders
     */
    public void displayAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("\n========== ALL ORDERS ==========");
        for (Order order : orders) {
            System.out.println(order);
        }
        System.out.println("=================================\n");
    }

    /**
     * Get total number of orders
     */
    public int getTotalOrders() {
        return orders.size();
    }

    /**
     * Get total revenue from all orders
     */
    public double getTotalRevenue() {
        double total = 0;
        for (Order order : orders) {
            if (order.getStatus() != Order.OrderStatus.CANCELLED) {
                total += order.getTotalAmount();
            }
        }
        return total;
    }

    /**
     * Remove order from the system
     */
    public boolean removeOrder(String orderId) {
        Order order = findOrderById(orderId);
        if (order != null) {
            orders.remove(order);
            System.out.println("Order removed: " + orderId);
            return true;
        }
        return false;
    }

    /**
     * Clear all orders
     */
    public void clearAllOrders() {
        orders.clear();
        orderCounter = 0;
        System.out.println("All orders cleared.");
    }
}

