package edu.metrostate.oodi.brewandbyte.model;

import java.io.ObjectInputStream;
import java.util.LinkedHashMap;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SerializedShopStore implements ShopStore {

    private final Path file;

    private record SavedIngredient(
    	    String name,
    	    int quantity,
    	    int lowInvThreshold
    	) implements Serializable {
    	}

    	private record SavedMenuItem(
    	    String name,
    	    BigDecimal price,
    	    String status,
    	    Map<String, Integer> ingredients
    	) implements Serializable {
    	}

    	private record SavedShop(
    	    List<SavedIngredient> ingredients,
    	    List<SavedMenuItem> menuItems
    	) implements Serializable {
    	}
    
    public SerializedShopStore(Path file) {
        this.file = file;
    }
    
    @Override
    public void save(ShopHandler shop) throws IOException {
        List<SavedIngredient> ingredients = new ArrayList<>();

        for (Ingredient ingredient : shop.getIngredients()) {
            ingredients.add(new SavedIngredient(
                ingredient.getName(),
                ingredient.getQuantity(),
                ingredient.getLowInvThreshold()
            ));
        }

        List<SavedMenuItem> menuItems = new ArrayList<>();

        for (MenuItem item : shop.getMenuItems()) {
            Map<String, Integer> savedIngredients = new LinkedHashMap<>();

            for (Map.Entry<Ingredient, Integer> entry : item.getIngredients().entrySet()) {
                savedIngredients.put(entry.getKey().getName(), entry.getValue());
            }

            menuItems.add(new SavedMenuItem(
                item.getName(),
                item.getPrice(),
                item.getStatus(),
                savedIngredients
            ));
        }

        SavedShop savedShop = new SavedShop(ingredients, menuItems);

        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(savedShop);
        }
    }

    @Override
    public ShopHandler load() throws IOException {
        SavedShop savedShop;

        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            savedShop = (SavedShop) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Could not load saved shop", e);
        }

        Menu menu = new Menu(new ArrayList<>());
        Inventory inventory = new Inventory();

        ShopHandler shop = new ShopHandler(menu, inventory);

        for (SavedIngredient ingredient : savedShop.ingredients()) {
            shop.addIngredient(new Ingredient(
                ingredient.name(),
                ingredient.quantity(),
                ingredient.lowInvThreshold(),
                menu
            ));
        }

        for (SavedMenuItem item : savedShop.menuItems()) {
            shop.addItem(item.name(), item.price(), item.status());

            for (Map.Entry<String, Integer> entry : item.ingredients().entrySet()) {
                shop.addIngredientToItem(
                    item.name(),
                    entry.getKey(),
                    entry.getValue()
                );
            }
        }

        ShopSetup.configureShop(shop);

        return shop;
    }
}

