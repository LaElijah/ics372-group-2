package edu.metrostate.oodi.brewandbyte.model;

import java.util.List;
import java.util.ArrayList;


public class Ingredient {
    private final String name;
    private int quantity;
    private final int lowInvThreshold;
    private final Menu menu;
    private final List<LowStockListener> listeners = new ArrayList<>();

    public void addLowStockListener(LowStockListener listener) {
        listeners.add(listener);
    }

    public Ingredient(String name, int quantity, int lowInvThreshold, Menu menu) {
        this.name = name;
        this.quantity = quantity;
        this.lowInvThreshold = lowInvThreshold;
        this.menu = menu;
    }

    public List<MenuItem> markOut() {
        quantity = 0;

        List<MenuItem> affectedItems = new ArrayList<>();

        for (MenuItem item : menu.getMenuItems()) {
            if (item.markUnavailableIfUses(this)) {
                affectedItems.add(item);
            }
        }

        return affectedItems;
    }

    public boolean useQuantity(int amount) {
        if (quantity < amount) {
            return false;
        }

        quantity -= amount;

        if (isLow()) {
            for (LowStockListener listener : listeners) {
                listener.onLowStock(this);
            }
        }

        return true;
    }

    public boolean hasQuantity(int amount) {
        return quantity >= amount;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }
    
    public int getLowInvThreshold() {
    	return lowInvThreshold;
    }

    public boolean isLow() {
        return quantity < lowInvThreshold;
    }
    
    public void restock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Restock amount must be greater than zero.");
        }

        quantity += amount;
    }
   
}
