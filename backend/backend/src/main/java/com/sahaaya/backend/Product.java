package com.sahaaya.backend;

public class Product {
    private String name;
    private String category;
    private double price;
    private String sellerEmail; // new field

    // Constructor
    public Product() {}

    public Product(String name, String category, double price, String sellerEmail) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.sellerEmail = sellerEmail;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getSellerEmail() { return sellerEmail; }
    public void setSellerEmail(String sellerEmail) { this.sellerEmail = sellerEmail; }
}
