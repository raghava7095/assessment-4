package com.raghava.jpa.service;
import com.raghava.jpa.entity.Product;
import com.raghava.jpa.util.JPAUtil;
import jakarta.persistence.*;
import java.util.List;
public class ProductService {
    public void hi() {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Product p1 = new Product("Watch", 1200.00, List.of("Fast Processor", "High RAM"));
            Product p2 = new Product("Camera", 25000, List.of("High Resolution Camera", "Long Battery Life"));
            em.persist(p1);
            em.persist(p2);
            List<Product> products = em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
            for (Product p : products) {
                System.out.println("Product Name: " + p.getName());
                System.out.println("Price: " + p.getPrice());
                int i = 1;
                for (String feature : p.getFeatures()) {
                    System.out.println("Feature " + i + ": " + feature);
                    i++;
                }
                System.out.println("--------------------");
            }
            tx.commit();
            System.out.println("Transaction committed");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
                System.out.println("Transaction rolled back");
            }
        } finally {
            em.close();
        }
    }
}
