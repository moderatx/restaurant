package com.student.restaurant.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Order {
    private int id;
    private Customer customer;
    private int tableNumber;
    private List<OrderItem> items;
    private OrderStatus status;
    private LocalDateTime createdAt;

    public Order(int id, Customer customer, int tableNumber) {
        this(id, customer, tableNumber, new ArrayList<>(), OrderStatus.NEW, LocalDateTime.now());
    }

    public Order(int id, Customer customer, int tableNumber, List<OrderItem> items,
                 OrderStatus status, LocalDateTime createdAt) {
        this.id = id;
        setCustomer(customer);
        setTableNumber(tableNumber);
        this.items = items == null ? new ArrayList<>() : new ArrayList<>(items);
        this.status = status == null ? OrderStatus.NEW : status;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer is required for an order.");
        }
        this.customer = customer;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Table number must be greater than 0.");
        }
        this.tableNumber = tableNumber;
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status == null ? OrderStatus.NEW : status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt;
    }

    public void addItem(MenuItem item, int quantity) {
        if (item == null) {
            throw new IllegalArgumentException("Menu item cannot be empty.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }
        if (!item.isAvailable()) {
            throw new IllegalArgumentException("This menu item is not available.");
        }

        for (OrderItem orderItem : items) {
            if (orderItem.getItem().getId() == item.getId()) {
                orderItem.setQuantity(orderItem.getQuantity() + quantity);
                status = OrderStatus.IN_PROGRESS;
                return;
            }
        }

        items.add(new OrderItem(item, quantity));
        status = OrderStatus.IN_PROGRESS;
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void completeOrder() {
        status = OrderStatus.COMPLETED;
    }

    public String getDisplayDetails() {
        StringBuilder details = new StringBuilder();
        details.append("Order #").append(id).append(System.lineSeparator());
        details.append("Customer: ").append(customer.getFullName()).append(System.lineSeparator());
        details.append("Table: ").append(tableNumber).append(System.lineSeparator());
        details.append("Created: ").append(createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))).append(System.lineSeparator());
        details.append("Status: ").append(status).append(System.lineSeparator());
        details.append("Items:").append(System.lineSeparator());

        if (items.isEmpty()) {
            details.append("  No items added yet.").append(System.lineSeparator());
        } else {
            for (OrderItem item : items) {
                details.append("  - ").append(item.getDisplayDetails()).append(System.lineSeparator());
            }
        }

        double subtotal = calculateTotal();
        details.append(String.format(Locale.US, "Subtotal: $%.2f%n", subtotal));
        details.append(String.format(Locale.US, "Total: $%.2f", subtotal));
        return details.toString();
    }
}
