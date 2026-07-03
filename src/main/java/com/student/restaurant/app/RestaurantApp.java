package com.student.restaurant.app;

import com.student.restaurant.model.Customer;
import com.student.restaurant.model.MenuItem;
import com.student.restaurant.model.Order;
import com.student.restaurant.model.Payment;
import com.student.restaurant.model.PaymentMethod;
import com.student.restaurant.service.CustomerService;
import com.student.restaurant.service.MenuService;
import com.student.restaurant.service.OrderService;
import com.student.restaurant.service.ReportService;
import com.student.restaurant.storage.FileStorageService;
import com.student.restaurant.util.InputHelper;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class RestaurantApp {
    private final InputHelper inputHelper;
    private final MenuService menuService;
    private final CustomerService customerService;
    private final OrderService orderService;
    private final ReportService reportService;
    private final FileStorageService fileStorageService;

    public RestaurantApp() {
        inputHelper = new InputHelper();
        menuService = new MenuService();
        customerService = new CustomerService();
        orderService = new OrderService();
        reportService = new ReportService();
        fileStorageService = new FileStorageService();
    }

    public void start() {
        System.out.println("Welcome to the Restaurant Management System.");
        boolean running = true;

        while (running) {
            showMainMenu();
            int choice = inputHelper.readInt("Enter your choice: ");
            running = handleUserChoice(choice);
        }
    }

    private void showMainMenu() {
        System.out.println();
        System.out.println("====================================");
        System.out.println(" RESTAURANT MANAGEMENT SYSTEM");
        System.out.println("====================================");
        System.out.println("1. Add Food Item");
        System.out.println("2. Add Drink Item");
        System.out.println("3. View Menu");
        System.out.println("4. Search Menu Item");
        System.out.println("5. Register Customer");
        System.out.println("6. View Customers");
        System.out.println("7. Create New Order");
        System.out.println("8. Add Item To Order");
        System.out.println("9. View Order Details");
        System.out.println("10. Complete Payment");
        System.out.println("11. View All Orders");
        System.out.println("12. View Sales Report");
        System.out.println("13. Save Data");
        System.out.println("14. Load Data");
        System.out.println("0. Exit");
        System.out.println("====================================");
    }

    private boolean handleUserChoice(int choice) {
        switch (choice) {
            case 1:
                addFoodItem();
                break;
            case 2:
                addDrinkItem();
                break;
            case 3:
                viewMenu();
                break;
            case 4:
                searchMenuItem();
                break;
            case 5:
                registerCustomer();
                break;
            case 6:
                viewCustomers();
                break;
            case 7:
                createOrder();
                break;
            case 8:
                addItemToOrder();
                break;
            case 9:
                viewOrderDetails();
                break;
            case 10:
                completePayment();
                break;
            case 11:
                viewAllOrders();
                break;
            case 12:
                viewSalesReport();
                break;
            case 13:
                saveData();
                break;
            case 14:
                loadData();
                break;
            case 0:
                System.out.println("Thank you. Goodbye!");
                return false;
            default:
                System.out.println("Invalid choice. Please select a number from the menu.");
                break;
        }
        return true;
    }

    private void addFoodItem() {
        System.out.println();
        System.out.println("Add Food Item");
        String name = inputHelper.readNonEmptyString("Name: ");
        double price = inputHelper.readPositiveDouble("Price: ");
        String category = inputHelper.readNonEmptyString("Category: ");
        int preparationTime = inputHelper.readPositiveInt("Preparation time in minutes: ");
        boolean vegetarian = inputHelper.readYesNo("Vegetarian");

        try {
            MenuItem item = menuService.addFoodItem(name, price, category, preparationTime, vegetarian);
            System.out.println("Food item added: " + item.getDisplayDetails());
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not add food item: " + exception.getMessage());
        }
    }

    private void addDrinkItem() {
        System.out.println();
        System.out.println("Add Drink Item");
        String name = inputHelper.readNonEmptyString("Name: ");
        double price = inputHelper.readPositiveDouble("Price: ");
        String category = inputHelper.readNonEmptyString("Category: ");
        String size = inputHelper.readNonEmptyString("Size: ");
        boolean cold = inputHelper.readYesNo("Cold");

        try {
            MenuItem item = menuService.addDrinkItem(name, price, category, size, cold);
            System.out.println("Drink item added: " + item.getDisplayDetails());
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not add drink item: " + exception.getMessage());
        }
    }

    private void viewMenu() {
        System.out.println();
        System.out.println("Menu Items");
        List<MenuItem> items = menuService.getAllItems();
        if (items.isEmpty()) {
            System.out.println("No menu items available yet.");
            return;
        }

        for (MenuItem item : items) {
            System.out.println(item.getDisplayDetails());
        }
    }

    private void searchMenuItem() {
        System.out.println();
        String keyword = inputHelper.readNonEmptyString("Search by name: ");
        List<MenuItem> results = menuService.searchByName(keyword);

        if (results.isEmpty()) {
            System.out.println("No menu items matched your search.");
            return;
        }

        System.out.println("Search Results");
        for (MenuItem item : results) {
            System.out.println(item.getDisplayDetails());
        }
    }

    private void registerCustomer() {
        System.out.println();
        System.out.println("Register Customer");
        String fullName = inputHelper.readNonEmptyString("Full name: ");
        String phoneNumber = inputHelper.readNonEmptyString("Phone number: ");

        try {
            Customer customer = customerService.registerCustomer(fullName, phoneNumber);
            System.out.println("Customer registered: " + customer.getDisplayDetails());
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not register customer: " + exception.getMessage());
        }
    }

    private void viewCustomers() {
        System.out.println();
        System.out.println("Customers");
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers registered yet.");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer.getDisplayDetails());
        }
    }

    private void createOrder() {
        System.out.println();
        System.out.println("Create New Order");
        int customerId = inputHelper.readPositiveInt("Customer ID: ");
        Customer customer = customerService.findById(customerId);
        if (customer == null) {
            System.out.println("Customer was not found. Please register the customer first.");
            return;
        }

        int tableNumber = inputHelper.readPositiveInt("Table number: ");
        try {
            Order order = orderService.createOrder(customer, tableNumber);
            System.out.println("Order created successfully. Order ID: " + order.getId());
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not create order: " + exception.getMessage());
        }
    }

    private void addItemToOrder() {
        System.out.println();
        System.out.println("Add Item To Order");
        int orderId = inputHelper.readPositiveInt("Order ID: ");
        int menuItemId = inputHelper.readPositiveInt("Menu item ID: ");
        int quantity = inputHelper.readPositiveInt("Quantity: ");

        MenuItem item = menuService.findById(menuItemId);
        if (item == null) {
            System.out.println("Menu item was not found.");
            return;
        }

        try {
            orderService.addItemToOrder(orderId, item, quantity);
            System.out.println("Item added to order.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not add item: " + exception.getMessage());
        }
    }

    private void viewOrderDetails() {
        System.out.println();
        int orderId = inputHelper.readPositiveInt("Order ID: ");
        Order order = orderService.findById(orderId);
        if (order == null) {
            System.out.println("Order was not found.");
            return;
        }

        System.out.println(order.getDisplayDetails());
    }

    private void completePayment() {
        System.out.println();
        System.out.println("Complete Payment");
        int orderId = inputHelper.readPositiveInt("Order ID: ");
        Order order = orderService.findById(orderId);
        if (order == null) {
            System.out.println("Order was not found.");
            return;
        }

        double total = order.calculateTotal();
        System.out.printf(Locale.US, "Order total: $%.2f%n", total);
        PaymentMethod method = inputHelper.readPaymentMethod("Payment method");
        double amount = inputHelper.readPositiveDouble("Payment amount: ");

        try {
            Payment payment = orderService.completeOrder(orderId, method, amount);
            System.out.println("Payment completed. Payment ID: " + payment.getPaymentId());
            if (method == PaymentMethod.CASH && amount > total) {
                System.out.printf(Locale.US, "Change: $%.2f%n", amount - total);
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not complete payment: " + exception.getMessage());
        }
    }

    private void viewAllOrders() {
        System.out.println();
        System.out.println("All Orders");
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders created yet.");
            return;
        }

        for (Order order : orders) {
            System.out.printf(Locale.US, "#%d | Customer: %s | Table: %d | Total: $%.2f | Status: %s%n",
                    order.getId(),
                    order.getCustomer().getFullName(),
                    order.getTableNumber(),
                    order.calculateTotal(),
                    order.getStatus());
        }
    }

    private void viewSalesReport() {
        System.out.println();
        String report = reportService.generateSalesReport(
                orderService.getAllOrders(),
                menuService.getAllItems(),
                customerService.getAllCustomers());
        System.out.println(report);
    }

    private void saveData() {
        try {
            fileStorageService.saveAll(
                    menuService.getAllItems(),
                    customerService.getAllCustomers(),
                    orderService.getAllOrders());
            System.out.println("Data saved to the data folder.");
        } catch (IOException exception) {
            System.out.println("Could not save data: " + exception.getMessage());
        }
    }

    private void loadData() {
        try {
            List<MenuItem> menuItems = fileStorageService.loadMenuItems();
            List<Customer> customers = fileStorageService.loadCustomers();
            menuService.replaceItems(menuItems);
            customerService.replaceCustomers(customers);

            System.out.println("Loaded " + menuItems.size() + " menu items and "
                    + customers.size() + " customers.");
            System.out.println("Order CSV files are saved as summaries only and are not reconstructed when loading.");
        } catch (IOException exception) {
            System.out.println("Could not load data: " + exception.getMessage());
        }
    }
}
