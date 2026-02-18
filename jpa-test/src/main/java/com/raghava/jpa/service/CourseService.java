package com.raghava.jpa.service;
import com.raghava.jpa.entity.Course;
import com.raghava.jpa.entity.Location;
import com.raghava.jpa.util.JPAUtil;
import jakarta.persistence.*;
public class CourseService {
    public void hi() {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        Location loc = new Location("ABC Institute","MG Road","Hyderabad");
        Course course = new Course("Java Full Stack",45000,loc);
        em.persist(course);
        em.getTransaction().commit();
        em.close();
        System.out.println("Finished.");
    }
}
