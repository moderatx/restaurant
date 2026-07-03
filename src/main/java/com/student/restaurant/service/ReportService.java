package com.student.restaurant.service;

import com.student.restaurant.model.Customer;
import com.student.restaurant.model.MenuItem;
import com.student.restaurant.model.Order;
import com.student.restaurant.model.OrderItem;
import com.student.restaurant.model.OrderStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ReportService {
    public String generateSalesReport(List<Order> orders, List<MenuItem> menuItems, List<Customer> customers) {
        int completedOrders = 0;
        double totalRevenue = 0;
        Map<String, Integer> itemCounts = new HashMap<>();

        for (Order order : orders) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                completedOrders++;
                totalRevenue += order.calculateTotal();

                for (OrderItem orderItem : order.getItems()) {
                    String itemName = orderItem.getItem().getName();
                    int oldCount = itemCounts.getOrDefault(itemName, 0);
                    itemCounts.put(itemName, oldCount + orderItem.getQuantity());
                }
            }
        }

        double averageOrderValue = completedOrders == 0 ? 0 : totalRevenue / completedOrders;
        String mostOrderedItem = findMostOrderedItem(itemCounts);

        return String.format(Locale.US,
                "===== Sales Report =====%n"
                        + "Completed orders: %d%n"
                        + "Total revenue: $%.2f%n"
                        + "Average order value: $%.2f%n"
                        + "Total menu items: %d%n"
                        + "Total customers: %d%n"
                        + "Most ordered item: %s%n"
                        + "========================%n",
                completedOrders,
                totalRevenue,
                averageOrderValue,
                menuItems.size(),
                customers.size(),
                mostOrderedItem);
    }

    private String findMostOrderedItem(Map<String, Integer> itemCounts) {
        if (itemCounts.isEmpty()) {
            return "Not available yet";
        }

        String bestName = "";
        int bestCount = 0;
        for (Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
            if (entry.getValue() > bestCount) {
                bestName = entry.getKey();
                bestCount = entry.getValue();
            }
        }
        return bestName + " (" + bestCount + " sold)";
    }
}
