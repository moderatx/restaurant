package com.student.restaurant.model;

public class RestaurantTable {
    private int tableNumber;
    private int capacity;
    private boolean occupied;

    public RestaurantTable(int tableNumber, int capacity, boolean occupied) {
        setTableNumber(tableNumber);
        setCapacity(capacity);
        this.occupied = occupied;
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

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Table capacity must be greater than 0.");
        }
        this.capacity = capacity;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
}
