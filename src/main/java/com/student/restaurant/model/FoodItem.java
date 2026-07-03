package com.student.restaurant.model;

import java.util.Locale;

public class FoodItem extends MenuItem {
    private int preparationTimeMinutes;
    private boolean vegetarian;

    public FoodItem(int id, String name, double price, String category,
                    boolean available, int preparationTimeMinutes, boolean vegetarian) {
        super(id, name, price, category, available);
        setPreparationTimeMinutes(preparationTimeMinutes);
        this.vegetarian = vegetarian;
    }

    public int getPreparationTimeMinutes() {
        return preparationTimeMinutes;
    }

    public void setPreparationTimeMinutes(int preparationTimeMinutes) {
        if (preparationTimeMinutes < 0) {
            throw new IllegalArgumentException("Preparation time cannot be negative.");
        }
        this.preparationTimeMinutes = preparationTimeMinutes;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }

    @Override
    public String getDisplayDetails() {
        return String.format(Locale.US,
                "[Food] #%d %s | %s | $%.2f | Prep: %d min | Vegetarian: %s | Available: %s",
                getId(), getName(), getCategory(), calculatePrice(), preparationTimeMinutes,
                vegetarian ? "Yes" : "No", isAvailable() ? "Yes" : "No");
    }
}
