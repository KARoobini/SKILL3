package com.klu.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klu.entity.Product;
import com.klu.util.ProductUtil;

public class ProductDao {

    public void addProduct(Product p) {
        Transaction tx = null;

        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Product> sortByPriceAsc() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Product p ORDER BY p.price ASC", Product.class).list();
        }
    }

    public List<Product> sortByPriceDesc() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Product p ORDER BY p.price DESC", Product.class).list();
        }
    }

    public List<Product> sortByQuantityDesc() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class).list();
        }
    }

    public List<Product> getProductsWithPagination(int start, int size) {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            Query<Product> q = s.createQuery("FROM Product", Product.class);
            q.setFirstResult(start);
            q.setMaxResults(size);
            return q.list();
        }
    }

    public Long countAllProducts() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        }
    }

    public Long countAvailableProducts() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class).uniqueResult();
        }
    }

    public void countByCategory() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            List<Object[]> list =
                s.createQuery("SELECT p.category, COUNT(p) FROM Product p GROUP BY p.category").list();

            for (Object[] obj : list) {
                System.out.println(obj[0] + " : " + obj[1]);
            }
        }
    }

    public void minMaxPrice() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            Object[] result =
                (Object[]) s.createQuery("SELECT MIN(p.price), MAX(p.price) FROM Product p").uniqueResult();

            System.out.println("Min Price: " + result[0]);
            System.out.println("Max Price: " + result[1]);
        }
    }

    public void groupByCategory() {
        countByCategory();
    }

    public List<Product> getProductsByPriceRange(int min, int max) {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            Query<Product> q =
                s.createQuery("FROM Product p WHERE p.price BETWEEN :min AND :max", Product.class);

            q.setParameter("min", min);
            q.setParameter("max", max);

            return q.list();
        }
    }

    public List<Product> nameStartsWith(String val) {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Product p WHERE p.name LIKE :v", Product.class)
                    .setParameter("v", val + "%")
                    .list();
        }
    }

    public List<Product> nameEndsWith(String val) {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Product p WHERE p.name LIKE :v", Product.class)
                    .setParameter("v", "%" + val)
                    .list();
        }
    }

    public List<Product> nameContains(String val) {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Product p WHERE p.name LIKE :v", Product.class)
                    .setParameter("v", "%" + val + "%")
                    .list();
        }
    }

    public List<Product> nameWithExactLength(int len) {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Product p WHERE LENGTH(p.name) = :len", Product.class)
                    .setParameter("len", len)
                    .list();
        }
    }
}