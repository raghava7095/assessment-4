package com.raghava.jpa.entity;
import jakarta.persistence.*;
@Embeddable
public class Location {
    private String instituteName;
    private String address;
    private String city;
    public Location(){
    }
    public Location(String instituteName, String address, String city) {
        this.instituteName = instituteName;
        this.address = address;
        this.city = city;
    }
}