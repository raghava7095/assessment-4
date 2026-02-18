package com.raghava.jpa.entity;

import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "products")
public class Product{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private double price;
    @ElementCollection
    @CollectionTable(
            name = "product_features",
            joinColumns = @JoinColumn(name = "product_id")
    )
    @Column(name = "feature")
    private List<String> features;

    public Product() {}

    public Product(String name, double price, List<String> features) {
        this.name = name;
        this.price = price;
        this.features = features;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public List<String> getFeatures() {
        return features;
    }
    public void setFeatures(List<String> features) {
        this.features = features;
    }
}