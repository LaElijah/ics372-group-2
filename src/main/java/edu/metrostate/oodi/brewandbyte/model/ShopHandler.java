package edu.metrostate.oodi.brewandbyte.model;

import edu.metrostate.oodi.brewandbyte.model.Menu;
import edu.metrostate.oodi.brewandbyte.model.MenuItem;
import java.math.BigDecimal;

import java.util.List;

public class ShopHandler {
    private final Menu menu;
    private final Inventory inventory;
    private final Queue queue;

    public ShopHandler(Menu menu) {
        this(menu, new Inventory());
    }

    public ShopHandler(Menu menu, Inventory inventory) {
        this.menu = menu;
        this.inventory = inventory;
        this.queue = new Queue();
    }

    public void addItem(String name, BigDecimal price, String status) {
        menu.addItem(name, price, status);
    }

    public void updateItemPrice(String name, BigDecimal price) {
        menu.changeItemPrice(name, price);
    }

    public List<MenuItem> getMenuItems() {
        return menu.getMenuItems();
    }

    public List<MenuItem> getAvailableMenuItems() {
        return menu.getAvailableMenuItems();
    }

    public List<Ingredient> getIngredients() {
        return inventory.getIngredients();
    }
    
    public Queue getQueue() {
        return queue;
    }
    
    public Menu getMenu() {
        return menu;
    }

    public void addIngredient(Ingredient ingredient) {
        inventory.addIngredient(ingredient);
    }

    public Ingredient getIngredient(String name) {
        return inventory.getIngredient(name);
    }
    
    public void addIngredientToItem(String itemName, String ingredientName, int amount) {
        MenuItem item = menu.getMenuItem(itemName);
        Ingredient ingredient = inventory.getIngredient(ingredientName);

        if (item == null) {
            throw new IllegalArgumentException("Menu item does not exist");
        }

        if (ingredient == null) {
            throw new IllegalArgumentException("Ingredient does not exist");
        }

        item.addIngredient(ingredient, amount);
    }
    
    public List<MenuItem> markIngredientOut(String ingredientName) {
        Ingredient ingredient = inventory.getIngredient(ingredientName);

        if (ingredient == null) {
            throw new IllegalArgumentException("Ingredient does not exist");
        }

        return ingredient.markOut();
    }
    
    public void restockIngredient(String ingredientName, int amount) {
        Ingredient ingredient = inventory.getIngredient(ingredientName);

        if (ingredient == null) {
            throw new IllegalArgumentException("Ingredient does not exist.");
        }

        ingredient.restock(amount);
    }
}
