package com.raghava.jpa.service;
import com.raghava.jpa.entity.Student;
import com.raghava.jpa.util.JPAUtil;
import jakarta.persistence.*;
public class StudentService {
    public void hi(){
        System.out.println("Starting JPA...");
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        Student s = new Student("Raghavendra Suryanarayana", 21);
        em.persist(s);
        em.getTransaction().commit();
        em.close();
        System.out.println("Finished.");
    }
}