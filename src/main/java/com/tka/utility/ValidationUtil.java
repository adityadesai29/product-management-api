package com.tka.utility;

import com.tka.entity.Products;
import com.tka.exceptions.InvalidProductException;

public class ValidationUtil {

    // Validate full product object
    public static void validateProduct(Products product) {
        if (product == null) {
            throw new InvalidProductException("Product cannot be null");
        }
        if (!isValidId(product.getId())) {
            throw new InvalidProductException("Invalid product ID");
        }
        if (!isValidName(product.getName())) {
            throw new InvalidProductException("Invalid product name");
        }
        if (!isValidPrice(product.getPrice())) {
            throw new InvalidProductException("Invalid product price");
        }
        if (!isValidQty(product.getQty())) {
            throw new InvalidProductException("Invalid product quantity");
        }
        if (!isValidCategory(product.getCategory())) {
            throw new InvalidProductException("Invalid product category");
        }
    }

    // Individual field validators
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.length() <= 100;
    }

    public static boolean isValidPrice(double price) {
        return price > 0;
    }

    public static boolean isValidQty(int qty) {
        return qty >= 0;
    }

    public static boolean isValidCategory(String category) {
        return category != null && !category.trim().isEmpty() && category.length() <= 50;
    }

    public static boolean isValidId(int id) {
        return id > 0;
    }
}