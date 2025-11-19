package com.tienda;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class HibernateProductRepository {

    private static SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    // CREATE
    public Product addProduct(Product product) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(product);
            tx.commit();
            return product;
        }
    }

    // READ BY ID
    public Product getProductById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Product.class, id);
        }
    }

    // READ ALL
    public List<Product> getAllProducts() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Product", Product.class).list();
        }
    }

    // UPDATE
    public boolean updateProduct(Product product) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(product);
            tx.commit();
            return true;
        }
    }

    // DELETE
    public boolean deleteProduct(int id) {
        try (Session session = sessionFactory.openSession()) {
            Product p = session.get(Product.class, id);
            if (p == null) return false;

            Transaction tx = session.beginTransaction();
            session.remove(p);
            tx.commit();
            return true;
        }
    }
}
