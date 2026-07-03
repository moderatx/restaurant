package com.student.restaurant.model;

import java.util.Locale;

public class DrinkItem extends MenuItem {
    private String size;
    private boolean cold;

    public DrinkItem(int id, String name, double price, String category,
                     boolean available, String size, boolean cold) {
        super(id, name, price, category, available);
        setSize(size);
        this.cold = cold;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (size == null || size.trim().isEmpty()) {
            this.size = "Regular";
        } else {
            this.size = size.trim();
        }
    }

    public boolean isCold() {
        return cold;
    }

    public void setCold(boolean cold) {
        this.cold = cold;
    }

    @Override
    public String getDisplayDetails() {
        return String.format(Locale.US,
                "[Drink] #%d %s | %s | $%.2f | Size: %s | Cold: %s | Available: %s",
                getId(), getName(), getCategory(), calculatePrice(), size,
                cold ? "Yes" : "No", isAvailable() ? "Yes" : "No");
    }
}
