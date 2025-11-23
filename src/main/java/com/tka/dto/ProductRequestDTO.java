package com.tka.dto;

public class ProductRequestDTO {
    private String name;
    private double price;
    private int qty;
    private String category;

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}