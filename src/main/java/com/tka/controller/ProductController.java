package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.tka.dto.ProductDto;
import com.tka.entity.Products;
import com.tka.service.ProductService;

@RestController
@RequestMapping("/api/products") // unified base path
public class ProductController {

    @Autowired
    private ProductService service;

    // CREATE
    @PostMapping
    public ResponseEntity<Products> addProduct(@RequestBody Products product) {
        Products saved = service.addProduct(product);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // READ - Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Products> getProductById(@PathVariable int id) {
        Products product = service.getProductById(id);
        return ResponseEntity.ok(product);
    }

    // DELETE by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById(@PathVariable int id) {
        boolean deleted = service.deleteProductById(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Products> updateProductById(@PathVariable int id, @RequestBody Products product) {
        product.setId(id);
        Products updated = service.updateProductById(product);
        return ResponseEntity.ok(updated);
    }

    // Get products by category and min price
    @GetMapping("/by-category-min-price")
    public ResponseEntity<List<Products>> getProductsByCategory(
            @RequestParam String category, @RequestParam Double price) {
        return ResponseEntity.ok(service.getProductsByCategory(category, price));
    }

    // Projection: name + price DTO
    @GetMapping("/name-price")
    public ResponseEntity<List<ProductDto>> namePrice() {
        return ResponseEntity.ok(service.NamePrice());
    }

    // Count
    @GetMapping("/count")
    public ResponseEntity<Long> rowCounts() {
        return ResponseEntity.ok(service.rowCounts());
    }

    // Desc order
    @GetMapping("/desc-order")
    public ResponseEntity<List<Products>> descOrder() {
        return ResponseEntity.ok(service.descOrder());
    }

    // Name pattern
    @GetMapping("/by-name-pattern/{name}")
    public ResponseEntity<List<Products>> namePattern(@PathVariable String name) {
        return ResponseEntity.ok(service.NamePattern(name));
    }

    // Price range
    @GetMapping("/by-price-range")
    public ResponseEntity<List<Products>> priceRange(@RequestParam double p1, @RequestParam double p2) {
        return ResponseEntity.ok(service.priceRange(p1, p2));
    }

    // Delete discontinued
    @DeleteMapping("/delete-discontinued")
    public ResponseEntity<Long> deleteDiscontinuedProduct() {
        return ResponseEntity.ok(service.deleteDiscontinuedProduct());
    }

    // Update category by percentage
    @PutMapping("/update-category-percentage")
    public ResponseEntity<Long> updateByPercentage(@RequestParam String category, @RequestParam double percentage) {
        return ResponseEntity.ok(service.updatebyPercentage(category, percentage));
    }

    // Pagination
    @GetMapping("/pagination")
    public ResponseEntity<List<Products>> pagination(
            @RequestParam int startingPage, @RequestParam int endingPage) {
        return ResponseEntity.ok(service.pagination(startingPage, endingPage));
    }

    // Unique product by ID
    @GetMapping("/unique")
    public ResponseEntity<Products> singleUniqueProduct(@RequestParam int id) {
        return ResponseEntity.ok(service.SingleUniqueProduct(id));
    }

    // Distinct categories
    @GetMapping("/distinct-categories")
    public ResponseEntity<List<String>> differentCategories() {
        return ResponseEntity.ok(service.DifferentCategories());
    }

    // Stock availability
    @GetMapping("/availability")
    public ResponseEntity<List<Products>> availability(@RequestParam int value) {
        return ResponseEntity.ok(service.Availability(value));
    }

    // Delete products below qty
    @DeleteMapping("/delete-below-qty")
    public ResponseEntity<String> deleteProductsBelowQty(@RequestParam int minqty) {
        int deletedCount = service.deleteProductsBelowQty(minqty);
        return ResponseEntity.ok("Deleted Products Count: " + deletedCount);
    }

    // Cheapest product
    @GetMapping("/cheapest")
    public ResponseEntity<Products> cheapestPrice() {
        return ResponseEntity.ok(service.cheapestPrice());
    }

    // Products in X or Y categories
    @GetMapping("/xor-y")
    public ResponseEntity<List<Products>> xorY(@RequestParam List<String> category) {
        return ResponseEntity.ok(service.XorY(category));
    }

    // Exclude category
    @GetMapping("/exclude-category")
    public ResponseEntity<List<Products>> excludeProductsByCategory(@RequestParam String category) {
        return ResponseEntity.ok(service.excludeProductsByCategory(category));
    }

    // Average price
    @GetMapping("/avg-price")
    public ResponseEntity<String> avgPrice() {
        double price = service.avgPrice();
        return ResponseEntity.ok("Avg Aggregated price is : " + price);
    }
}