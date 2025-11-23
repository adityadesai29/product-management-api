package com.tka.utility;

import java.util.List;
import java.util.stream.Collectors;

import com.tka.dto.ProductCategoryDTO;
import com.tka.dto.ProductDeleteResponseDTO;
import com.tka.dto.ProductListDTO;
import com.tka.dto.ProductPriceRangeDTO;
import com.tka.dto.ProductRequestDTO;
import com.tka.dto.ProductResponseDTO;
import com.tka.dto.ProductSummaryDTO;
import com.tka.entity.Products;

public class ProductMapper {

    // 🔹 Request DTO → Entity (for Create/Update)
    public static Products toEntity(ProductRequestDTO dto) {
        Products product = new Products();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQty(dto.getQty());
        product.setCategory(dto.getCategory());
        product.setActive(true); // default active
        return product;
    }

    // 🔹 Entity → Response DTO (for Read)
    public static ProductResponseDTO toResponseDTO(Products product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setQty(product.getQty());
        dto.setCategory(product.getCategory());
        dto.setCreatedAt(product.getCreatedAt());
        dto.setUpdatedAt(product.getUpdatedAt());
        return dto;
    }

    // 🔹 Entity → Delete Response DTO
    public static ProductDeleteResponseDTO toDeleteResponseDTO(Products product, String message) {
        return new ProductDeleteResponseDTO(product.getId(), message);
    }

    // 🔹 Entity List → ProductListDTO
    public static ProductListDTO toListDTO(List<Products> products) {
        List<ProductResponseDTO> dtos = products.stream()
                .map(ProductMapper::toResponseDTO)
                .collect(Collectors.toList());
        return new ProductListDTO(dtos);
    }

    // 🔹 Entity List → ProductCategoryDTO
    public static ProductCategoryDTO toCategoryDTO(String category, List<Products> products) {
        List<ProductResponseDTO> dtos = products.stream()
                .map(ProductMapper::toResponseDTO)
                .collect(Collectors.toList());
        return new ProductCategoryDTO(category, dtos);
    }

    // 🔹 Entity List → ProductPriceRangeDTO
    public static ProductPriceRangeDTO toPriceRangeDTO(double min, double max, List<Products> products) {
        List<ProductResponseDTO> dtos = products.stream()
                .map(ProductMapper::toResponseDTO)
                .collect(Collectors.toList());
        return new ProductPriceRangeDTO(min, max, dtos);
    }

    // 🔹 Entity → ProductSummaryDTO (Full projection: all fields)
    public static ProductSummaryDTO toFullSummaryDTO(Products product) {
        return new ProductSummaryDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQty(),
                product.getCategory(),
                product.isActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    // 🔹 Entity → ProductSummaryDTO (id only)
    public static ProductSummaryDTO toIdSummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId());
    }

    // 🔹 Entity → ProductSummaryDTO (id + name)
    public static ProductSummaryDTO toIdNameSummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getName());
    }

    // 🔹 Entity → ProductSummaryDTO (id + price)
    public static ProductSummaryDTO toIdPriceSummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getPrice());
    }

    // 🔹 Entity → ProductSummaryDTO (id + qty)
    public static ProductSummaryDTO toIdQtySummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getQty());
    }

    // 🔹 Entity → ProductSummaryDTO (id + name + price)
    public static ProductSummaryDTO toIdNamePriceSummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getName(), product.getPrice());
    }

    // 🔹 Entity → ProductSummaryDTO (id + name + qty)
    public static ProductSummaryDTO toIdNameQtySummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getName(), product.getQty());
    }

    // 🔹 Entity → ProductSummaryDTO (id + price + qty)
    public static ProductSummaryDTO toIdPriceQtySummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getPrice(), product.getQty());
    }

    // 🔹 Entity → ProductSummaryDTO (id + name + category)
    public static ProductSummaryDTO toIdNameCategorySummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getName(), product.getCategory());
    }

    // 🔹 Entity → ProductSummaryDTO (id + name + createdAt)
    public static ProductSummaryDTO toIdNameCreatedSummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getName(), product.getCreatedAt());
    }

    // 🔹 Entity → ProductSummaryDTO (id + name + updatedAt)
    public static ProductSummaryDTO toIdNameUpdatedSummaryDTO(Products product) {
        return new ProductSummaryDTO(product.getId(), product.getName(), product.getUpdatedAt(), true);
    }

    // 🔹 Entity List → List of ProductSummaryDTO (full)
    public static List<ProductSummaryDTO> toFullSummaryList(List<Products> products) {
        return products.stream()
                .map(ProductMapper::toFullSummaryDTO)
                .collect(Collectors.toList());
    }
}