package com.student.restaurant.model;

import java.time.LocalDateTime;

public class Payment {
    private int paymentId;
    private int orderId;
    private double amount;
    private PaymentMethod method;
    private LocalDateTime paidAt;

    public Payment(int paymentId, int orderId, double amount, PaymentMethod method, LocalDateTime paidAt) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        setAmount(amount);
        setMethod(method);
        this.paidAt = paidAt == null ? LocalDateTime.now() : paidAt;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Payment amount cannot be negative.");
        }
        this.amount = amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        if (method == null) {
            throw new IllegalArgumentException("Payment method is required.");
        }
        this.method = method;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt == null ? LocalDateTime.now() : paidAt;
    }
}
