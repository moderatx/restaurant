package com.student.restaurant.model;

import java.util.Locale;

public class OrderItem {
    private MenuItem item;
    private int quantity;

    public OrderItem(MenuItem item, int quantity) {
        setItem(item);
        setQuantity(quantity);
    }

    public MenuItem getItem() {
        return item;
    }

    public void setItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be empty.");
        }
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return item.calculatePrice() * quantity;
    }

    public String getDisplayDetails() {
        return String.format(Locale.US, "%s x %d = $%.2f", item.getName(), quantity, getSubtotal());
    }
}
