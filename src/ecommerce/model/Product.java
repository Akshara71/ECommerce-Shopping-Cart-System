package ecommerce.model;

import java.util.Objects;

public class Product {

    private final String id;
    private String name;
    private Money price;
    private int stockQuantity;

    public Product(String id, String name, Money price, int stockQuantity) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty.");
        }
        this.id = id.trim();
        setName(name);
        setPrice(price);
        setStockQuantity(stockQuantity);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    public Money getPrice() {
        return price;
    }

    public void setPrice(Money price) {
        if (price == null) {
            throw new IllegalArgumentException("Product price cannot be null.");
        }
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative: " + stockQuantity);
        }
        this.stockQuantity = stockQuantity;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to reduce must be positive.");
        }
        if (quantity > this.stockQuantity) {
            throw new IllegalStateException(
                "Insufficient stock for " + name + ". Available: " + stockQuantity + ", Requested: " + quantity
            );
        }
        this.stockQuantity -= quantity;
    }

    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to add must be positive.");
        }
        this.stockQuantity += quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return id.equals(product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Product{id='" + id + "', name='" + name + "', price=" + price + ", stock=" + stockQuantity + "}";
    }
}