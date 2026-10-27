package uk.ac.westminster.products_api;

public class Product {

    private Long id;
    private String name;
    private double price;

    // No-arg constructor: Jackson needs this to build a Product from a POST body
    public Product() {
    }

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // ---- Getters (from Tutorial 2) ----
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // ---- Setters (new in Tutorial 3, Activity 1 Task 1) ----
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}