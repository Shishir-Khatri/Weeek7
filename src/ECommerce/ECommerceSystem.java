package ECommerce;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a product in the system.
 */
class Product {
    String productId;
    String name;
    double price;
    int stockQuantity;

    /**
     * Get product details.
     */
    void getDetails() {
        System.out.println("Product ID: " + productId + ", Name: " + name + ", Price: " + price + ", Stock: " + stockQuantity);
    }

    /**
     * Check if the product is available.
     */
    boolean checkAvailability(int quantity) {
        return stockQuantity >= quantity;
    }
}

/**
 * Represents a shopping cart for a customer.
 */
class ShoppingCart {
    Map<Product, Integer> cartItems = new HashMap<>();
    double totalPrice = 0;

    /**
     * Add product to the cart.
     */
    void addProduct(Product product, int quantity) {
        if (product.checkAvailability(quantity)) {
            cartItems.put(product, cartItems.getOrDefault(product, 0) + quantity);
            calculateTotalPrice();
            System.out.println(quantity + " " + product.name + "(s) added to cart.");
        } else {
            System.out.println("Not enough stock for " + product.name);
        }
    }

    /**
     * Remove product from the cart.
     */
    void removeProduct(Product product) {
        cartItems.remove(product);
        calculateTotalPrice();
        System.out.println(product.name + " removed from cart.");
    }

    /**
     * Calculate the total price of the cart.
     */
    void calculateTotalPrice() {
        totalPrice = 0;
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            totalPrice += entry.getKey().price * entry.getValue();
        }
    }

    /**
     * View items in the cart.
     */
    void viewCartItems() {
        System.out.println("Cart Items:");
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            System.out.println(entry.getKey().name + " x " + entry.getValue() + " = " + (entry.getKey().price * entry.getValue()));
        }
        System.out.println("Total Price: " + totalPrice);
    }
}

/**
 * Represents a customer in the system.
 */
class Customer {
    String customerId;
    String name;
    String email;
    String password;
    ShoppingCart cart = new ShoppingCart();

    /**
     * Register a new customer.
     */
    void register() {
        System.out.println(name + " registered successfully.");
    }

    /**
     * Login a customer.
     */
    void login() {
        System.out.println(name + " logged in successfully.");
    }

    /**
     * View a list of products.
     */
    void viewProducts(List<Product> products) {
        for (Product p : products) {
            p.getDetails();
        }
    }

    /**
     * Add a product to the shopping cart.
     */
    void addToCart(Product product, int quantity) {
        cart.addProduct(product, quantity);
    }

    /**
     * Proceed to checkout.
     */
    void checkout() {
        cart.viewCartItems();
        System.out.println(name + " checked out successfully. Total: " + cart.totalPrice);
    }
}

/**
 * Main class to test the e-commerce system.
 */
public class ECommerceSystem {
    public static void main(String[] args) {
        Product p1 = new Product();
        p1.productId = "P001";
        p1.name = "Laptop";
        p1.price = 50000;
        p1.stockQuantity = 5;

        Product p2 = new Product();
        p2.productId = "P002";
        p2.name = "Mouse";
        p2.price = 500;
        p2.stockQuantity = 20;

        List<Product> products = new ArrayList<>();
        products.add(p1);
        products.add(p2);

        Customer c1 = new Customer();
        c1.customerId = "C001";
        c1.name = "Sita";

        c1.register();
        c1.login();
        c1.viewProducts(products);
        c1.addToCart(p1, 1);
        c1.addToCart(p2, 2);
        c1.checkout();
    }
}
