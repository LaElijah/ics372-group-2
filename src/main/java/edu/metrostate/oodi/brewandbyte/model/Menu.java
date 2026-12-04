package edu.metrostate.oodi.brewandbyte.model;

import java.util.List;
import java.util.Collections;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ArrayList;

public class Menu {
    private final List<MenuItem> menuItems;

    public Menu(List<MenuItem> menuItems) {
        this.menuItems = new ArrayList<>(menuItems);
    }

    public List<MenuItem> getMenuItems() {
        return Collections.unmodifiableList(menuItems);
    }
    
    public void addItem(String name, BigDecimal price, String status) {
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be more than zero");
        }

        if (getMenuItem(name) != null) {
            throw new IllegalArgumentException("Item already exists on the menu");
        }

        menuItems.add(new MenuItem(name, price, status));
    }
    
    public void changeItemPrice(String name, BigDecimal price) {
        MenuItem item = getMenuItem(name);

        if (item == null) {
            throw new IllegalArgumentException("Item does not exist");
        }

        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be more than zero");
        }

        item.updatePrice(price);
    }
   
    public MenuItem getMenuItem(String name) {
        for (MenuItem item : menuItems) {
            if (item.getName().equals(name)) {
                return item;
            }
        }

        return null;
    }
    
    public List<MenuItem> getAvailableMenuItems() {
        List<MenuItem> availableItems = new ArrayList<>();

        for (MenuItem item : menuItems) {
            if (item.isAvailable()) {
                availableItems.add(item);
            }
        }

        return availableItems;
    }

}
