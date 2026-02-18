package com.raghava.jpa.service;
import com.raghava.jpa.entity.*;
import com.raghava.jpa.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.Arrays;
public class PublisherService {
    public void savePublisher() {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Title t1 = new Title("Core Java", 500);
            Title t2 = new Title("Spring Boot", 700);
            Publisher publisher =
                    new Publisher("OReilly", Arrays.asList(t1, t2));
            em.persist(publisher);
            em.persist(t1);
            em.persist(t2);
            tx.commit();
            System.out.println("Saved Successfully");
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
        } finally {
            em.close();
        }
    }
    public void displayPublisher(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Publisher publisher =
                    em.find(Publisher.class, id);
            System.out.println("Publisher: " + publisher.getName());
            for (Title t : publisher.getTitles()) {
                System.out.println("Title: " + t.getName());
                System.out.println("Price: " + t.getPrice());
            }
        } finally {
            em.close();
        }
    }
}
