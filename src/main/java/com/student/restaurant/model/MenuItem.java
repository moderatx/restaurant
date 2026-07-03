package com.student.restaurant.model;

public abstract class MenuItem {
    private int id;
    private String name;
    private double price;
    private String category;
    private boolean available;

    public MenuItem(int id, String name, double price, String category, boolean available) {
        this.id = id;
        setName(name);
        setPrice(price);
        setCategory(category);
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Menu item name cannot be empty.");
        }
        this.name = name.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            this.category = "General";
        } else {
            this.category = category.trim();
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double calculatePrice() {
        return price;
    }

    public abstract String getDisplayDetails();
}
