package com.tka.dto;

import java.time.LocalDateTime;

public class ProductSummaryDTO {
    private int id;
    private String name;
    private double price;
    private int qty;
    private String category;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 🔹 Full constructor (all fields)
    public ProductSummaryDTO(int id, String name, double price, int qty,
                             String category, boolean isActive,
                             LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.category = category;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // 🔹 Minimal constructor (id only)
    public ProductSummaryDTO(int id) {
        this.id = id;
    }

    // 🔹 Common projection: id + name
    public ProductSummaryDTO(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 🔹 Common projection: id + price
    public ProductSummaryDTO(int id, double price) {
        this.id = id;
        this.price = price;
    }

    // 🔹 Common projection: id + qty
    public ProductSummaryDTO(int id, int qty) {
        this.id = id;
        this.qty = qty;
    }

    // 🔹 Common projection: id + name + price
    public ProductSummaryDTO(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // 🔹 Common projection: id + name + qty
    public ProductSummaryDTO(int id, String name, int qty) {
        this.id = id;
        this.name = name;
        this.qty = qty;
    }

    // 🔹 Common projection: id + price + qty
    public ProductSummaryDTO(int id, double price, int qty) {
        this.id = id;
        this.price = price;
        this.qty = qty;
    }

    // 🔹 Common projection: id + name + category
    public ProductSummaryDTO(int id, String name, String category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }

    // 🔹 Common projection: id + name + createdAt
    public ProductSummaryDTO(int id, String name, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
    }

    // 🔹 Common projection: id + name + updatedAt
    public ProductSummaryDTO(int id, String name, LocalDateTime updatedAt, boolean dummy) {
        this.id = id;
        this.name = name;
        this.updatedAt = updatedAt;
    }

    // Getters and setters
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

    public boolean getIsActive() { return isActive; }
    public void setIsActive(boolean isActive) { this.isActive = isActive; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}