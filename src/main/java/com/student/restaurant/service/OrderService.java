package com.student.restaurant.service;

import com.student.restaurant.model.Customer;
import com.student.restaurant.model.MenuItem;
import com.student.restaurant.model.Order;
import com.student.restaurant.model.OrderStatus;
import com.student.restaurant.model.Payment;
import com.student.restaurant.model.PaymentMethod;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OrderService {
    private List<Order> orders;
    private List<Payment> payments;
    private int nextOrderId;
    private int nextPaymentId;

    public OrderService() {
        orders = new ArrayList<>();
        payments = new ArrayList<>();
        nextOrderId = 1;
        nextPaymentId = 1;
    }

    public Order createOrder(Customer customer, int tableNumber) {
        Order order = new Order(nextOrderId++, customer, tableNumber);
        orders.add(order);
        return order;
    }

    public void addItemToOrder(int orderId, MenuItem item, int quantity) {
        Order order = findById(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order was not found.");
        }
        if (order.getStatus() == OrderStatus.COMPLETED) {
            throw new IllegalArgumentException("Completed orders cannot be changed.");
        }
        order.addItem(item, quantity);
    }

    public Payment completeOrder(int orderId, PaymentMethod method, double paymentAmount) {
        Order order = findById(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order was not found.");
        }
        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order has no items.");
        }
        if (order.getStatus() == OrderStatus.COMPLETED) {
            throw new IllegalArgumentException("Order is already completed.");
        }

        double total = order.calculateTotal();
        if (paymentAmount < total) {
            throw new IllegalArgumentException(String.format(Locale.US,
                    "Payment is too low. Total is $%.2f.", total));
        }

        order.completeOrder();
        int points = (int) Math.floor(total);
        order.getCustomer().addLoyaltyPoints(points);

        Payment payment = new Payment(nextPaymentId++, orderId, paymentAmount, method, LocalDateTime.now());
        payments.add(payment);
        return payment;
    }

    public Order findById(int id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments);
    }
}
