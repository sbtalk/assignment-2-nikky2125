package com.demo.spring.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product{

    @Id
    //  @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long pid;

    private String name;

    private Double price;

    private String category;

    public Product() {
    }

    public Product(Long pid, String name, Double price, String category) {
        this.pid = pid;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}