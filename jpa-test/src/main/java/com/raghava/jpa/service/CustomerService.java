package com.raghava.jpa.service;
import com.raghava.jpa.entity.Customer;
import com.raghava.jpa.util.JPAUtil;
import jakarta.persistence.*;
public class CustomerService {
    public void hi(){
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        Customer c = new Customer("hiii@gmail.com","Raghavendra Suryanarayana","1234567809");
        em.persist(c);
        em.getTransaction().commit();
        em.close();
        System.out.println("Finished.");
    }
}