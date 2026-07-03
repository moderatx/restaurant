package com.student.restaurant.service;

import com.student.restaurant.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private List<Customer> customers;
    private int nextCustomerId;

    public CustomerService() {
        customers = new ArrayList<>();
        nextCustomerId = 1;
    }

    public Customer registerCustomer(String fullName, String phoneNumber) {
        Customer customer = new Customer(nextCustomerId++, fullName, phoneNumber, 0);
        customers.add(customer);
        return customer;
    }

    public void addLoadedCustomer(Customer customer) {
        if (customer == null) {
            return;
        }
        customers.add(customer);
        if (customer.getId() >= nextCustomerId) {
            nextCustomerId = customer.getId() + 1;
        }
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    public Customer findById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    public void replaceCustomers(List<Customer> loadedCustomers) {
        customers = new ArrayList<>();
        nextCustomerId = 1;
        if (loadedCustomers == null) {
            return;
        }
        for (Customer customer : loadedCustomers) {
            addLoadedCustomer(customer);
        }
    }
}
