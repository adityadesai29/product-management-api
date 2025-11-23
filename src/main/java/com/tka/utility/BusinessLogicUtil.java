package com.tka.utility;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.tka.dao.ProductDao;
import com.tka.entity.Products;

@Component
public class BusinessLogicUtil {

    public List<Products> filterByMinPrice(List<Products> products, double minPrice) {
        return products.stream()
                       .filter(p -> p.getPrice() >= minPrice)
                       .collect(Collectors.toList());
    }

    public List<Products> sortByPriceDesc(List<Products> products) {
        return products.stream()
                       .sorted((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()))
                       .collect(Collectors.toList());
    }

    public List<Products> filterByNamePattern(List<Products> products, String name) {
        return products.stream()
                       .filter(p -> p.getName() != null && p.getName().contains(name))
                       .collect(Collectors.toList());
    }

    public long deleteDiscontinued(ProductDao dao) {
        List<Products> products = dao.getAllProducts();
        long count = products.stream()
                             .filter(p -> !p.isActive())
                             .peek(p -> dao.deleteProductById(p.getId()))
                             .count();
        return count;
    }

    public long updateCategoryPriceByPercentage(ProductDao dao, String category, double percentage) {
        List<Products> products = dao.getProductsByCategory(category);
        products.forEach(p -> {
            double newPrice = p.getPrice() + (p.getPrice() * percentage / 100);
            p.setPrice(newPrice);
            dao.updateProductById(p);
        });
        return products.size();
    }

    public List<Products> paginate(List<Products> products, int start, int end) {
        int from = Math.max(0, start);
        int to = Math.min(end, products.size());
        if (from >= to) return List.of();
        return products.subList(from, to);
    }

    public List<String> distinctCategories(List<Products> products) {
        return products.stream()
                       .map(Products::getCategory)
                       .filter(c -> c != null && !c.isBlank())
                       .distinct()
                       .collect(Collectors.toList());
    }

    public List<Products> filterByQty(List<Products> products, int minQty) {
        return products.stream()
                       .filter(p -> p.getQty() >= minQty)
                       .collect(Collectors.toList());
    }

    public int deleteBelowQty(ProductDao dao, int minQty) {
        List<Products> products = dao.getAllProducts();
        int count = 0;
        for (Products p : products) {
            if (p.getQty() < minQty) {
                dao.deleteProductById(p.getId());
                count++;
            }
        }
        return count;
    }

    public Products findCheapest(List<Products> products) {
        return products.stream()
                       .min((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                       .orElse(null);
    }

    public List<Products> filterByCategories(List<Products> products, List<String> categories) {
        if (categories == null || categories.isEmpty()) return List.of();
        return products.stream()
                       .filter(p -> categories.contains(p.getCategory()))
                       .collect(Collectors.toList());
    }

    public List<Products> excludeCategory(List<Products> products, String category) {
        return products.stream()
                       .filter(p -> p.getCategory() == null || !p.getCategory().equalsIgnoreCase(category))
                       .collect(Collectors.toList());
    }

    public double calculateAveragePrice(List<Products> products) {
        return products.stream()
                       .mapToDouble(Products::getPrice)
                       .average()
                       .orElse(0.0);
    }
}