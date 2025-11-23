package com.tka.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.ProductDao;
import com.tka.dto.ProductDto;
import com.tka.entity.Products;
import com.tka.exceptions.InvalidProductException;
import com.tka.exceptions.ProductNotFoundException;
import com.tka.utility.ValidationUtil;
import com.tka.utility.BusinessLogicUtil;

@Service
public class ProductService {

    @Autowired
    private ProductDao dao;

    @Autowired
    private BusinessLogicUtil businessLogicUtil;

    public Products addProduct(Products product) {
        ValidationUtil.validateProduct(product);
        dao.addProduct(product); // Assuming this persists the product
        return product; // Return the actual product object
    }

    // READ - Get product by ID
    public Products getProductById(int id) {
        if (!ValidationUtil.isValidId(id)) {
            throw new InvalidProductException("Invalid product ID");
        }
        Products product = dao.getProductById(id);
        if (product == null) {
            throw new ProductNotFoundException("Product with ID " + id + " not found");
        }
        return product;
    }

    // DELETE
    public boolean deleteProductById(int id) {
        if (!ValidationUtil.isValidId(id)) {
            throw new InvalidProductException("Invalid product ID for deletion");
        }
        boolean deleted = dao.deleteProductById(id);
        if (!deleted) {
            throw new ProductNotFoundException("Product with ID " + id + " not found for deletion");
        }
        return true; // deletion was successful
    }

    // UPDATE
    public Products updateProductById(Products product) {
        ValidationUtil.validateProduct(product);
        Products updated = dao.updateProductById(product);
        if (updated == null) {
            throw new ProductNotFoundException("Product with ID " + product.getId() + " not found for update");
        }
        return updated;
    }

    // Get products by category + min price
    public List<Products> getProductsByCategory(String category, Double price) {
        if (!ValidationUtil.isValidCategory(category)) {
            throw new InvalidProductException("Invalid category");
        }
        List<Products> products = dao.getProductsByCategory(category);
        return businessLogicUtil.filterByMinPrice(products, price);
    }

    // Projection: name + price
    public List<ProductDto> NamePrice() {
        return dao.getAllProducts().stream()
                  .map(p -> new ProductDto(p.getName(), p.getPrice()))
                  .collect(Collectors.toList());
    }

    // Count
    public long rowCounts() {
        return dao.getAllProducts().size();
    }

    // Desc order
    public List<Products> descOrder() {
        return businessLogicUtil.sortByPriceDesc(dao.getAllProducts());
    }

    // Name pattern
    public List<Products> NamePattern(String name) {
        return businessLogicUtil.filterByNamePattern(dao.getAllProducts(), name);
    }

    // Price range
    public List<Products> priceRange(double p1, double p2) {
        return dao.getProductsByPriceRange(p1, p2);
    }

    // Delete discontinued (isActive == false)
    public long deleteDiscontinuedProduct() {
        return businessLogicUtil.deleteDiscontinued(dao);
    }

    // Update category by percentage
    public long updatebyPercentage(String category, double percentage) {
        if (!ValidationUtil.isValidCategory(category)) {
            throw new InvalidProductException("Invalid category");
        }
        if (percentage == 0) {
            throw new InvalidProductException("Percentage cannot be zero");
        }
        return businessLogicUtil.updateCategoryPriceByPercentage(dao, category, percentage);
    }

    // Pagination
    public List<Products> pagination(int startingPage, int endingPage) {
        return businessLogicUtil.paginate(dao.getAllProducts(), startingPage, endingPage);
    }

    // Unique product
    public Products SingleUniqueProduct(int id) {
        return getProductById(id);
    }

    // Distinct categories
    public List<String> DifferentCategories() {
        return businessLogicUtil.distinctCategories(dao.getAllProducts());
    }

    // Availability by minimum quantity
    public List<Products> Availability(int value) {
        return businessLogicUtil.filterByQty(dao.getAllProducts(), value);
    }

    // Delete below qty
    public int deleteProductsBelowQty(int minqty) {
        return businessLogicUtil.deleteBelowQty(dao, minqty);
    }

    // Cheapest product
    public Products cheapestPrice() {
        return businessLogicUtil.findCheapest(dao.getAllProducts());
    }

    // Products in X or Y categories
    public List<Products> XorY(List<String> category) {
        return businessLogicUtil.filterByCategories(dao.getAllProducts(), category);
    }

    // Exclude category
    public List<Products> excludeProductsByCategory(String category) {
        return businessLogicUtil.excludeCategory(dao.getAllProducts(), category);
    }

    // Average price
    public double avgPrice() {
        return businessLogicUtil.calculateAveragePrice(dao.getAllProducts());
    }
}