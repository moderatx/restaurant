package com.student.restaurant.storage;

import com.student.restaurant.model.Customer;
import com.student.restaurant.model.DrinkItem;
import com.student.restaurant.model.FoodItem;
import com.student.restaurant.model.MenuItem;
import com.student.restaurant.model.Order;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FileStorageService {
    private final Path dataDirectory;

    public FileStorageService() {
        dataDirectory = Path.of("data");
    }

    public void saveMenuItems(List<MenuItem> menuItems) throws IOException {
        ensureDataDirectory();
        List<String> lines = new ArrayList<>();
        lines.add("type,id,name,price,category,available,extra1,extra2");

        for (MenuItem item : menuItems) {
            if (item instanceof FoodItem) {
                FoodItem food = (FoodItem) item;
                lines.add(String.join(",",
                        "FOOD",
                        String.valueOf(food.getId()),
                        escape(food.getName()),
                        String.valueOf(food.getPrice()),
                        escape(food.getCategory()),
                        String.valueOf(food.isAvailable()),
                        String.valueOf(food.getPreparationTimeMinutes()),
                        String.valueOf(food.isVegetarian())));
            } else if (item instanceof DrinkItem) {
                DrinkItem drink = (DrinkItem) item;
                lines.add(String.join(",",
                        "DRINK",
                        String.valueOf(drink.getId()),
                        escape(drink.getName()),
                        String.valueOf(drink.getPrice()),
                        escape(drink.getCategory()),
                        String.valueOf(drink.isAvailable()),
                        escape(drink.getSize()),
                        String.valueOf(drink.isCold())));
            }
        }

        Files.write(dataDirectory.resolve("menu.csv"), lines, StandardCharsets.UTF_8);
    }

    public void saveCustomers(List<Customer> customers) throws IOException {
        ensureDataDirectory();
        List<String> lines = new ArrayList<>();
        lines.add("id,fullName,phoneNumber,loyaltyPoints");

        for (Customer customer : customers) {
            lines.add(String.join(",",
                    String.valueOf(customer.getId()),
                    escape(customer.getFullName()),
                    escape(customer.getPhoneNumber()),
                    String.valueOf(customer.getLoyaltyPoints())));
        }

        Files.write(dataDirectory.resolve("customers.csv"), lines, StandardCharsets.UTF_8);
    }

    public void saveOrders(List<Order> orders) throws IOException {
        ensureDataDirectory();
        List<String> lines = new ArrayList<>();
        lines.add("id,customerName,tableNumber,total,status,createdAt");

        for (Order order : orders) {
            lines.add(String.join(",",
                    String.valueOf(order.getId()),
                    escape(order.getCustomer().getFullName()),
                    String.valueOf(order.getTableNumber()),
                    String.format(Locale.US, "%.2f", order.calculateTotal()),
                    order.getStatus().name(),
                    order.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)));
        }

        Files.write(dataDirectory.resolve("orders.csv"), lines, StandardCharsets.UTF_8);
    }

    public List<MenuItem> loadMenuItems() throws IOException {
        Path file = dataDirectory.resolve("menu.csv");
        List<MenuItem> menuItems = new ArrayList<>();
        if (!Files.exists(file)) {
            return menuItems;
        }

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (int i = 1; i < lines.size(); i++) {
            List<String> values = parseCsvLine(lines.get(i));
            if (values.size() < 8) {
                continue;
            }

            try {
                String type = values.get(0);
                int id = Integer.parseInt(values.get(1));
                String name = values.get(2);
                double price = Double.parseDouble(values.get(3));
                String category = values.get(4);
                boolean available = Boolean.parseBoolean(values.get(5));

                if ("FOOD".equalsIgnoreCase(type)) {
                    int prepTime = Integer.parseInt(values.get(6));
                    boolean vegetarian = Boolean.parseBoolean(values.get(7));
                    menuItems.add(new FoodItem(id, name, price, category, available, prepTime, vegetarian));
                } else if ("DRINK".equalsIgnoreCase(type)) {
                    String size = values.get(6);
                    boolean cold = Boolean.parseBoolean(values.get(7));
                    menuItems.add(new DrinkItem(id, name, price, category, available, size, cold));
                }
            } catch (NumberFormatException exception) {
                System.out.println("Skipping invalid menu row: " + lines.get(i));
            }
        }

        return menuItems;
    }

    public List<Customer> loadCustomers() throws IOException {
        Path file = dataDirectory.resolve("customers.csv");
        List<Customer> customers = new ArrayList<>();
        if (!Files.exists(file)) {
            return customers;
        }

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (int i = 1; i < lines.size(); i++) {
            List<String> values = parseCsvLine(lines.get(i));
            if (values.size() < 4) {
                continue;
            }

            try {
                int id = Integer.parseInt(values.get(0));
                String fullName = values.get(1);
                String phoneNumber = values.get(2);
                int loyaltyPoints = Integer.parseInt(values.get(3));
                customers.add(new Customer(id, fullName, phoneNumber, loyaltyPoints));
            } catch (NumberFormatException exception) {
                System.out.println("Skipping invalid customer row: " + lines.get(i));
            }
        }

        return customers;
    }

    public void saveAll(List<MenuItem> menuItems, List<Customer> customers, List<Order> orders) throws IOException {
        saveMenuItems(menuItems);
        saveCustomers(customers);
        saveOrders(orders);
    }

    private void ensureDataDirectory() throws IOException {
        if (!Files.exists(dataDirectory)) {
            Files.createDirectories(dataDirectory);
        }
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        String safe = value.replace("\"", "\"\"");
        if (safe.contains(",") || safe.contains("\"") || safe.contains("\n")) {
            return "\"" + safe + "\"";
        }
        return safe;
    }

    private List<String> parseCsvLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char character = line.charAt(i);
            if (character == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (character == ',' && !inQuotes) {
                values.add(current.toString());
                current.setLength(0);
            } else {
                current.append(character);
            }
        }
        values.add(current.toString());
        return values;
    }
}
