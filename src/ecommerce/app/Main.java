package ecommerce.app;

import ecommerce.model.Cart;
import ecommerce.model.CartItem;
import ecommerce.model.Money;
import ecommerce.model.Product;

/**
 * Entry point to test and demonstrate Module 1 (CO1) functionality.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== E-Commerce Shopping Cart System (Module 1 Demo) ===\n");

        // 1. Create Products using Money
        Product laptop = new Product("P101", "Laptop", Money.of(55000.00, "INR"), 5);
        Product mouse = new Product("P102", "Wireless Mouse", Money.of(1200.00, "INR"), 10);
        Product keyboard = new Product("P103", "Mechanical Keyboard", Money.of(3500.00, "INR"), 4);

        System.out.println("Available Products:");
        System.out.println(" - " + laptop);
        System.out.println(" - " + mouse);
        System.out.println(" - " + keyboard);

        // 2. Create a Cart and add items
        Cart cart = new Cart("INR");
        cart.addItem(laptop, 1);
        cart.addItem(mouse, 2);
        cart.addItem(keyboard, 1);

        // Adding the same product again automatically merges quantity
        cart.addItem(mouse, 1);

        System.out.println("\n--- Shopping Cart Summary ---");
        for (CartItem item : cart.getItems()) {
            System.out.println(" * " + item);
        }
        System.out.println("Total Item Count: " + cart.getTotalItemCount());
        System.out.println("Cart Subtotal:    " + cart.calculateSubtotal());

        // 3. Test Update and Remove
        cart.updateItemQuantity("P102", 2); // Change Wireless Mouse quantity back to 2
        cart.removeItem("P103");            // Remove Mechanical Keyboard

        System.out.println("\n--- Updated Cart Summary ---");
        for (CartItem item : cart.getItems()) {
            System.out.println(" * " + item);
        }
        System.out.println("Updated Subtotal: " + cart.calculateSubtotal());

        // 4. Test Validation / Invariant Protection
        System.out.println("\n--- Testing Invariant Protection ---");
        try {
            cart.addItem(laptop, 10); // Exceeds stock of 5!
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}