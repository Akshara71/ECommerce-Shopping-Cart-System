package ecommerce.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer's shopping cart.
 * Demonstrates encapsulation, defensive copying, and invariant enforcement.
 */
public class Cart {

    private final String currency;
    // Maps Product ID -> CartItem to prevent duplicate entries of the same product
    private final Map<String, CartItem> items;

    public Cart(String currency) {
        if (currency == null || currency.trim().isEmpty()) {
            throw new IllegalArgumentException("Cart currency cannot be null or empty.");
        }
        this.currency = currency.trim().toUpperCase();
        this.items = new LinkedHashMap<>();
    }

    public String getCurrency() {
        return currency;
    }

    // Adds a product to the cart or increases quantity if already present
    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to add must be positive.");
        }
        if (!product.getPrice().getCurrency().equals(this.currency)) {
            throw new IllegalArgumentException(
                "Product currency (" + product.getPrice().getCurrency()
                + ") does not match cart currency (" + this.currency + ")."
            );
        }

        CartItem existing = items.get(product.getId());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            items.put(product.getId(), new CartItem(product, quantity));
        }
    }

    // Updates the exact quantity of a product already in the cart
    public void updateItemQuantity(String productId, int newQuantity) {
        if (productId == null || !items.containsKey(productId)) {
            throw new IllegalArgumentException("Product not found in cart: " + productId);
        }
        if (newQuantity == 0) {
            removeItem(productId);
        } else {
            items.get(productId).setQuantity(newQuantity);
        }
    }

    // Removes a product completely from the cart
    public void removeItem(String productId) {
        if (productId == null || items.remove(productId) == null) {
            throw new IllegalArgumentException("Product not found in cart: " + productId);
        }
    }

    // Defensive copy: returns an unmodifiable list so external code cannot corrupt internal map
    public List<CartItem> getItems() {
        return Collections.unmodifiableList(new ArrayList<>(items.values()));
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int getTotalItemCount() {
        int total = 0;
        for (CartItem item : items.values()) {
            total += item.getQuantity();
        }
        return total;
    }

    // Calculates total before any discounts
    public Money calculateSubtotal() {
        Money total = Money.zero(currency);
        for (CartItem item : items.values()) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }

    public void clear() {
        items.clear();
    }

    @Override
    public String toString() {
        return "Cart{items=" + items.size() + ", subtotal=" + calculateSubtotal() + "}";
    }
} 