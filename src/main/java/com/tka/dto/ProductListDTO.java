package com.tka.dto;

import java.util.List;

public class ProductListDTO {
    private int count;
    private List<ProductResponseDTO> products;

    public ProductListDTO(List<ProductResponseDTO> products) {
        this.products = products;
        this.count = products.size();
    }

    // Getters and setters
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public List<ProductResponseDTO> getProducts() { return products; }
    public void setProducts(List<ProductResponseDTO> products) { this.products = products; }
}