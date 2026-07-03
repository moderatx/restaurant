package com.student.restaurant.service;

import com.student.restaurant.model.DrinkItem;
import com.student.restaurant.model.FoodItem;
import com.student.restaurant.model.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MenuService {
    private List<MenuItem> menuItems;
    private int nextItemId;

    public MenuService() {
        menuItems = new ArrayList<>();
        nextItemId = 1;
    }

    public FoodItem addFoodItem(String name, double price, String category,
                                int preparationTimeMinutes, boolean vegetarian) {
        FoodItem item = new FoodItem(nextItemId++, name, price, category, true,
                preparationTimeMinutes, vegetarian);
        menuItems.add(item);
        return item;
    }

    public DrinkItem addDrinkItem(String name, double price, String category,
                                  String size, boolean cold) {
        DrinkItem item = new DrinkItem(nextItemId++, name, price, category, true, size, cold);
        menuItems.add(item);
        return item;
    }

    public void addLoadedItem(MenuItem item) {
        if (item == null) {
            return;
        }
        menuItems.add(item);
        if (item.getId() >= nextItemId) {
            nextItemId = item.getId() + 1;
        }
    }

    public List<MenuItem> getAllItems() {
        return new ArrayList<>(menuItems);
    }

    public MenuItem findById(int id) {
        for (MenuItem item : menuItems) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public List<MenuItem> searchByName(String keyword) {
        List<MenuItem> results = new ArrayList<>();
        String searchText = keyword == null ? "" : keyword.toLowerCase();

        for (MenuItem item : menuItems) {
            if (item.getName().toLowerCase().contains(searchText)) {
                results.add(item);
            }
        }
        return results;
    }

    public void replaceItems(List<MenuItem> loadedItems) {
        menuItems = new ArrayList<>();
        nextItemId = 1;
        if (loadedItems == null) {
            return;
        }
        for (MenuItem item : loadedItems) {
            addLoadedItem(item);
        }
    }
}
