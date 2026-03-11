import cart.*;
import java.util.Scanner;
import orders.*;
import products.*;

/**
 * Main E-commerce System class
 * Demonstrates the complete e-commerce functionality
 */
public class ECommerceSystem {
    private ShoppingCart cart;
    private OrderManager orderManager;
    private static Scanner scanner = new Scanner(System.in);

    public ECommerceSystem() {
        this.cart = new ShoppingCart();
        this.orderManager = new OrderManager();
    }

    public static void main(String[] args) {
        ECommerceSystem system = new ECommerceSystem();
        system.run();
    }

    public void run() {
        System.out.println("================================================");
        System.out.println("     WELCOME TO E-COMMERCE SYSTEM");
        System.out.println("================================================");

        // Create sample products
        createSampleProducts();

        boolean exit = false;
        while (!exit) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    addToCart();
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    updateCart();
                    break;
                case 5:
                    removeFromCart();
                    break;
                case 6:
                    checkout();
                    break;
                case 7:
                    viewOrders();
                    break;
                case 8:
                    manageOrder();
                    break;
                case 9:
                    cart.clear();
                    System.out.println("Cart cleared.");
                    break;
                case 0:
                    exit = true;
                    System.out.println("Thank you for shopping with us!");
                    System.out.flush();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. View Products");
        System.out.println("2. Add to Cart");
        System.out.println("3. View Cart");
        System.out.println("4. Update Cart Quantity");
        System.out.println("5. Remove from Cart");
        System.out.println("6. Checkout");
        System.out.println("7. View Orders");
        System.out.println("8. Manage Order");
        System.out.println("9. Clear Cart");
        System.out.println("0. Exit");
        System.out.println("================================");
    }

    private void createSampleProducts() {
        // This will be stored in a product catalog for demonstration
        System.out.println("\nLoading product catalog...");
    }

    private void viewProducts() {
        System.out.println("\n========== AVAILABLE PRODUCTS ==========");
        
        // Electronics
        ElectronicsProduct laptop = new ElectronicsProduct(
            "Dell XPS 15", 1299.99, "15-inch laptop with Intel Core i7", 10,
            "Dell", "XPS 15", 24);
        ElectronicsProduct phone = new ElectronicsProduct(
            "iPhone 15 Pro", 999.99, "Latest smartphone", 25,
            "Apple", "iPhone 15 Pro", 12);
        ElectronicsProduct headphones = new ElectronicsProduct(
            "Sony WH-1000XM5", 349.99, "Premium noise-canceling headphones", 30,
            "Sony", "WH-1000XM5", 24);

        // Clothing
        ClothingProduct jacket = new ClothingProduct(
            "Winter Jacket", 89.99, "Warm winter jacket", 50,
            "M", "Black", "Polyester");
        ClothingProduct jeans = new ClothingProduct(
            "Classic Jeans", 49.99, "Comfortable denim jeans", 100,
            "32", "Blue", "Cotton");
        ClothingProduct tshirt = new ClothingProduct(
            "Cotton T-Shirt", 19.99, "100% cotton t-shirt", 200,
            "L", "White", "Cotton");

        // Books
        BookProduct book1 = new BookProduct(
            "The Great Gatsby", 12.99, "Classic American novel", 75,
            "F. Scott Fitzgerald", "978-0743273565", "Scribner", 1925);
        BookProduct book2 = new BookProduct(
            "1984", 14.99, "Dystopian social science fiction", 60,
            "George Orwell", "978-0451524935", "Signet Classic", 1949);
        BookProduct book3 = new BookProduct(
            "Clean Code", 39.99, "A Handbook of Agile Software Craftsmanship", 40,
            "Robert C. Martin", "978-0132350884", "Prentice Hall", 2008);

        // Display all products
        System.out.println("\n--- ELECTRONICS ---");
        System.out.println(laptop);
        System.out.println(phone);
        System.out.println(headphones);

        System.out.println("\n--- CLOTHING ---");
        System.out.println(jacket);
        System.out.println(jeans);
        System.out.println(tshirt);

        System.out.println("\n--- BOOKS ---");
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);

        System.out.println("==========================================\n");
    }

    private void addToCart() {
        System.out.println("\n========== ADD TO CART ==========");
        System.out.println("Enter product type:");
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Book");
        int type = getIntInput("Enter choice: ");

        String name;
        double price;
        String description;
        int stockQuantity;

        switch (type) {
            case 1:
                System.out.println("Adding Electronics...");
                System.out.print("Enter brand: ");
                String brand = scanner.nextLine();
                System.out.print("Enter model: ");
                String model = scanner.nextLine();
                price = getDoubleInput("Enter price: ");
                System.out.print("Enter description: ");
                description = scanner.nextLine();
                stockQuantity = getIntInput("Enter quantity: ");
                int warranty = getIntInput("Enter warranty months: ");
                
                ElectronicsProduct electronics = new ElectronicsProduct(
                    brand + " " + model, price, description, stockQuantity,
                    brand, model, warranty);
                addProductToCart(electronics);
                break;

            case 2:
                System.out.println("Adding Clothing...");
                System.out.print("Enter name: ");
                name = scanner.nextLine();
                price = getDoubleInput("Enter price: ");
                System.out.print("Enter description: ");
                description = scanner.nextLine();
                stockQuantity = getIntInput("Enter quantity: ");
                System.out.print("Enter size: ");
                String size = scanner.nextLine();
                System.out.print("Enter color: ");
                String color = scanner.nextLine();
                System.out.print("Enter material: ");
                String material = scanner.nextLine();
                
                ClothingProduct clothing = new ClothingProduct(
                    name, price, description, stockQuantity,
                    size, color, material);
                addProductToCart(clothing);
                break;

            case 3:
                System.out.println("Adding Book...");
                System.out.print("Enter title: ");
                name = scanner.nextLine();
                price = getDoubleInput("Enter price: ");
                System.out.print("Enter description: ");
                description = scanner.nextLine();
                stockQuantity = getIntInput("Enter quantity: ");
                System.out.print("Enter author: ");
                String author = scanner.nextLine();
                System.out.print("Enter ISBN: ");
                String isbn = scanner.nextLine();
                System.out.print("Enter publisher: ");
                String publisher = scanner.nextLine();
                int year = getIntInput("Enter publication year: ");
                
                BookProduct book = new BookProduct(
                    name, price, description, stockQuantity,
                    author, isbn, publisher, year);
                addProductToCart(book);
                break;

            default:
                System.out.println("Invalid product type.");
        }
    }

    private void addProductToCart(Product product) {
        int quantity = getIntInput("Enter quantity to add: ");
        cart.addItem(product, quantity);
    }

    private void viewCart() {
        cart.displayCart();
    }

    private void updateCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\n========== UPDATE CART ==========");
        cart.displayCart();
        System.out.print("Enter product name to update: ");
        String productName = scanner.nextLine();
        
        // Find product in cart
        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getName().equalsIgnoreCase(productName)) {
                int newQuantity = getIntInput("Enter new quantity: ");
                cart.updateQuantity(item.getProduct().getId(), newQuantity);
                return;
            }
        }
        System.out.println("Product not found in cart.");
    }

    private void removeFromCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\n========== REMOVE FROM CART ==========");
        cart.displayCart();
        System.out.print("Enter product name to remove: ");
        String productName = scanner.nextLine();
        
        // Find and remove product
        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getName().equalsIgnoreCase(productName)) {
                cart.removeItem(item.getProduct().getId());
                return;
            }
        }
        System.out.println("Product not found in cart.");
    }

    private void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty. Add items before checkout.");
            return;
        }

        System.out.println("\n========== CHECKOUT ==========");
        cart.displayCart();

        System.out.print("Enter your name: ");
        String customerName = scanner.nextLine();
        System.out.print("Enter shipping address: ");
        String shippingAddress = scanner.nextLine();

        System.out.println("\nOrder Summary:");
        System.out.println("Customer: " + customerName);
        System.out.println("Shipping to: " + shippingAddress);
        System.out.printf("Total: $%.2f\n", cart.getTotal());

        System.out.print("\nConfirm order (yes/no): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            Order order = orderManager.createOrder(cart, customerName, shippingAddress);
            if (order != null) {
                cart.clear();
                System.out.println("Order placed successfully!");
            }
        } else {
            System.out.println("Order cancelled.");
        }
    }

    private void viewOrders() {
        orderManager.displayAllOrders();
    }

    private void manageOrder() {
        if (orderManager.getTotalOrders() == 0) {
            System.out.println("No orders to manage.");
            return;
        }

        System.out.println("\n========== MANAGE ORDER ==========");
        System.out.print("Enter order ID: ");
        String orderId = scanner.nextLine();

        Order order = orderManager.findOrderById(orderId);
        if (order == null) {
            return;
        }

        order.displayOrder();

        System.out.println("\n1. Update Status");
        System.out.println("2. Cancel Order");
        System.out.println("3. View Details");
        int choice = getIntInput("Enter choice: ");

        switch (choice) {
            case 1:
                System.out.println("Select new status:");
                System.out.println("1. PROCESSING");
                System.out.println("2. SHIPPED");
                System.out.println("3. DELIVERED");
                int statusChoice = getIntInput("Enter choice: ");
                Order.OrderStatus newStatus;
                switch (statusChoice) {
                    case 1:
                        newStatus = Order.OrderStatus.PROCESSING;
                        break;
                    case 2:
                        newStatus = Order.OrderStatus.SHIPPED;
                        break;
                    case 3:
                        newStatus = Order.OrderStatus.DELIVERED;
                        break;
                    default:
                        System.out.println("Invalid status.");
                        return;
                }
                order.updateStatus(newStatus);
                break;

            case 2:
                order.cancel();
                break;

            case 3:
                order.displayOrder();
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            while (!scanner.hasNextInt()) {
                if (!scanner.hasNext()) {
                    System.exit(0);
                }
                System.out.println("Please enter a valid integer.");
                scanner.next();
                System.out.print(prompt);
            }
            int value = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            return value;
        } catch (java.util.NoSuchElementException e) {
            System.exit(0);
            return -1;
        }
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            while (!scanner.hasNextDouble()) {
                if (!scanner.hasNext()) {
                    System.exit(0);
                }
                System.out.println("Please enter a valid number.");
                scanner.next();
                System.out.print(prompt);
            }
            double value = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            return value;
        } catch (java.util.NoSuchElementException e) {
            System.exit(0);
            return -1;
        }
    }
}

