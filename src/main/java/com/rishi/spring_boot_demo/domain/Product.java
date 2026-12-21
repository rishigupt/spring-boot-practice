package com.rishi.spring_boot_demo.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Positive;

@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int stock;

    @Version
    private long version;

    protected Product(){}
    
    public Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }


    public void reserve(int quantity){
        if  (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to reserve must be positive");
        }
        if (this.stock < quantity) {
            throw new IllegalStateException("Not enough stock available");
        }
        this.stock -= quantity;
    }


    public Long getId() { return id; }

    public String getName() { return name; }

    public int getStock() { return stock; }

}
