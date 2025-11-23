package com.tka.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Products")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private double price; 

    @Column(nullable = false)
    private int qty;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(name = "is_active")
    private boolean isActive = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public Products() {}

    public Products(String name, double price, int qty, String category) {
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.category = category;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    public int getQty() { return qty; }

    public void setQty(int qty) { this.qty = qty; }

    public String getCategory() { return category; }

    public void setCategory(String category) { this.category = category; }

    public boolean isActive() { return isActive; }

    public void setActive(boolean active) { isActive = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Products [id=" + id + ", name=" + name + ", price=" + price +
               ", qty=" + qty + ", category=" + category + ", isActive=" + isActive +
               ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
    }
}