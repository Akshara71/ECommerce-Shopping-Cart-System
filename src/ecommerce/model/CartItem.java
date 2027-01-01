package ecommerce.model;

import java.util.Objects;

/**
 * Represents a single line item inside a shopping cart (Product + Quantity).
 */
public class CartItem {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        this.product = product;
        setQuantity(quantity);
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Cart item quantity must be at least 1.");
        }
        if (quantity > product.getStockQuantity()) {
            throw new IllegalStateException(
                "Requested quantity (" + quantity + ") exceeds available stock ("
                + product.getStockQuantity() + ") for " + product.getName()
            );
        }
        this.quantity = quantity;
    }

    // Calculates line total = unit price * quantity
    public Money getSubtotal() {
        return product.getPrice().multiply(quantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CartItem)) return false;
        CartItem cartItem = (CartItem) o;
        return product.equals(cartItem.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product);
    }

    @Override
    public String toString() {
        return product.getName() + " x " + quantity + " = " + getSubtotal();
    }
}