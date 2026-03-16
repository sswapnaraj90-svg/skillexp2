package com.example.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        // INSERT
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Product p1 = new Product("Laptop", "Gaming Laptop", 85000, 10);
            Product p2 = new Product("Mouse", "Wireless Mouse", 1500, 50);

            session.persist(p1);
            session.persist(p2);

            tx.commit();
            System.out.println("Products inserted successfully!");
        }

        // RETRIEVE
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product product = session.get(Product.class, 1);
            System.out.println("Retrieved: " + product);
        }

        // UPDATE
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Product product = session.get(Product.class, 1);
            product.setPrice(90000);
            product.setQuantity(8);
            session.update(product);
            tx.commit();
            System.out.println("Product updated successfully!");
        }

        // DELETE
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Product product = session.get(Product.class, 2);
            session.remove(product);
            tx.commit();
            System.out.println("Product deleted successfully!");
        }
    }
}