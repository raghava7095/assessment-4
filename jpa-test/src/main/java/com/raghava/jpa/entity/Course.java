package com.raghava.jpa.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private double courseFee;
    @Embedded
    private Location location;
    public Course(){
    }
    public Course(String title, double courseFee, Location location) {
        this.title = title;
        this.courseFee = courseFee;
        this.location = location;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public double getCourseFee() {
        return courseFee;
    }
    public void setCourseFee(double courseFee) {
        this.courseFee = courseFee;
    }
    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }
}