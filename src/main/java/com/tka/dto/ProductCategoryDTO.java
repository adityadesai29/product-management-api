package com.tka.dto;

import java.util.List;

public class ProductCategoryDTO {
    private String categoryName;
    private List<ProductResponseDTO> products;

    public ProductCategoryDTO(String categoryName, List<ProductResponseDTO> products) {
        this.categoryName = categoryName;
        this.products = products;
    }

    // Getters and setters
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public List<ProductResponseDTO> getProducts() { return products; }
    public void setProducts(List<ProductResponseDTO> products) { this.products = products; }
}