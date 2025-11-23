package com.tka.dto;

import java.util.List;

public class ProductPriceRangeDTO {
    private double minPrice;
    private double maxPrice;
    private List<ProductResponseDTO> products;

    public ProductPriceRangeDTO(double minPrice, double maxPrice, List<ProductResponseDTO> products) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.products = products;
    }

    // Getters and setters
    public double getMinPrice() { return minPrice; }
    public void setMinPrice(double minPrice) { this.minPrice = minPrice; }

    public double getMaxPrice() { return maxPrice; }
    public void setMaxPrice(double maxPrice) { this.maxPrice = maxPrice; }

    public List<ProductResponseDTO> getProducts() { return products; }
    public void setProducts(List<ProductResponseDTO> products) { this.products = products; }
}