package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Products;
import com.tka.exceptions.DatabaseAccessException;

@Repository
public class ProductDao {

    @Autowired
    private SessionFactory sessionFactory;

    // CREATE
    public Products addProduct(Products product) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.save(product);
            tx.commit();
            return product;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DatabaseAccessException("Error adding product: " + e.getMessage());
        }
    }

    // READ - Get product by ID
    public Products getProductById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Products.class, id);
        } catch (Exception e) {
            throw new DatabaseAccessException("Error fetching product by ID: " + e.getMessage());
        }
    }

    // READ - Get all products
    public List<Products> getAllProducts() {
        try (Session session = sessionFactory.openSession()) {
            Query<Products> query = session.createQuery("FROM Products", Products.class);
            return query.list();
        } catch (Exception e) {
            throw new DatabaseAccessException("Error fetching all products: " + e.getMessage());
        }
    }

    // UPDATE
    public Products updateProductById(Products product) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.merge(product); // safer for detached entities
            tx.commit();
            return product;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DatabaseAccessException("Error updating product: " + e.getMessage());
        }
    }

    // DELETE
    public boolean deleteProductById(int id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Products product = session.get(Products.class, id);
            if (product != null) {
                session.delete(product);
                tx.commit();
                return true;
            }
            tx.rollback();
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DatabaseAccessException("Error deleting product: " + e.getMessage());
        }
    }

    // EXTRA: Get products by category
    public List<Products> getProductsByCategory(String category) {
        try (Session session = sessionFactory.openSession()) {
            Query<Products> query = session.createQuery(
                "FROM Products p WHERE p.category = :category", Products.class);
            query.setParameter("category", category);
            return query.list();
        } catch (Exception e) {
            throw new DatabaseAccessException("Error fetching products by category: " + e.getMessage());
        }
    }

    // EXTRA: Get products by price range
    public List<Products> getProductsByPriceRange(double min, double max) {
        try (Session session = sessionFactory.openSession()) {
            Query<Products> query = session.createQuery(
                "FROM Products p WHERE p.price BETWEEN :min AND :max", Products.class);
            query.setParameter("min", min);
            query.setParameter("max", max);
            return query.list();
        } catch (Exception e) {
            throw new DatabaseAccessException("Error fetching products by price range: " + e.getMessage());
        }
    }

    // EXTRA: Pagination
    public List<Products> getProductsPaginated(int start, int size) {
        try (Session session = sessionFactory.openSession()) {
            Query<Products> query = session.createQuery("FROM Products", Products.class);
            query.setFirstResult(start);
            query.setMaxResults(size);
            return query.list();
        } catch (Exception e) {
            throw new DatabaseAccessException("Error fetching paginated products: " + e.getMessage());
        }
    }

    // EXTRA: Distinct categories
    public List<String> getDistinctCategories() {
        try (Session session = sessionFactory.openSession()) {
            Query<String> query = session.createQuery(
                "SELECT DISTINCT p.category FROM Products p", String.class);
            return query.list();
        } catch (Exception e) {
            throw new DatabaseAccessException("Error fetching distinct categories: " + e.getMessage());
        }
    }

    // EXTRA: Average price
    public double getAveragePrice() {
        try (Session session = sessionFactory.openSession()) {
            Query<Double> query = session.createQuery(
                "SELECT AVG(p.price) FROM Products p", Double.class);
            Double avg = query.uniqueResult();
            return avg != null ? avg : 0.0;
        } catch (Exception e) {
            throw new DatabaseAccessException("Error calculating average price: " + e.getMessage());
        }
    }
}