package com.student.restaurant.model;

public class Customer {
    private int id;
    private String fullName;
    private String phoneNumber;
    private int loyaltyPoints;

    public Customer(int id, String fullName, String phoneNumber, int loyaltyPoints) {
        this.id = id;
        setFullName(fullName);
        setPhoneNumber(phoneNumber);
        setLoyaltyPoints(loyaltyPoints);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        this.fullName = fullName.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            this.phoneNumber = "Not provided";
        } else {
            this.phoneNumber = phoneNumber.trim();
        }
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = Math.max(0, loyaltyPoints);
    }

    public void addLoyaltyPoints(int points) {
        if (points > 0) {
            loyaltyPoints += points;
        }
    }

    public String getDisplayDetails() {
        return String.format("#%d %s | Phone: %s | Loyalty points: %d",
                id, fullName, phoneNumber, loyaltyPoints);
    }
}
