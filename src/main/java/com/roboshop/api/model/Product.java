package com.roboshop.api.model;

public class Product {
    private Long id;
    private String name;
    private String description;
    private double price;
    private String category;
    private String imageUrl;
    private double rating;
    private boolean inStock;

    public Product(Long id, String name, String description, double price,
                   String category, String imageUrl, double rating, boolean inStock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.inStock = inStock;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getImageUrl() { return imageUrl; }
    public double getRating() { return rating; }
    public boolean isInStock() { return inStock; }
}
