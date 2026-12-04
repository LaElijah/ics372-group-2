package edu.metrostate.oodi.brewandbyte.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ShopStoreTest {
	
	@TempDir
	Path tempDir;
	
	@Test
	void theMenuComesBackAfterASave() throws IOException {
	    Menu menu = new Menu(List.of());
	    Inventory inventory = new Inventory();
	    ShopHandler shop = new ShopHandler(menu, inventory);

	    Ingredient coffeeBeans = new Ingredient("Coffee Beans", 100, 10, menu);
	    shop.addIngredient(coffeeBeans);

	    shop.addItem("Coffee", new BigDecimal("4.50"), "Available");
	    shop.addIngredientToItem("Coffee", "Coffee Beans", 2);

	    Path file = tempDir.resolve("shop.dat");
	    ShopStore store = new SerializedShopStore(file);

	    store.save(shop);

	    ShopHandler loadedShop = store.load();

	    assertEquals(1, loadedShop.getMenuItems().size());
	    assertEquals("Coffee", loadedShop.getMenuItems().get(0).getName());
	    assertEquals(new BigDecimal("4.50"), loadedShop.getMenuItems().get(0).getPrice());
	}
	
	@Test
	void anIngredientMarkedOutAfterLoadingTakesItsItemsOff() throws IOException {
	    Menu menu = new Menu(List.of());
	    Inventory inventory = new Inventory();
	    ShopHandler shop = new ShopHandler(menu, inventory);

	    Ingredient coffeeBeans = new Ingredient("Coffee Beans", 100, 10, menu);
	    Ingredient milk = new Ingredient("Milk", 100, 10, menu);

	    shop.addIngredient(coffeeBeans);
	    shop.addIngredient(milk);

	    shop.addItem("Coffee", new BigDecimal("4.50"), "Available");
	    shop.addIngredientToItem("Coffee", "Coffee Beans", 2);
	    shop.addIngredientToItem("Coffee", "Milk", 1);

	    Path file = tempDir.resolve("shop.dat");
	    ShopStore store = new SerializedShopStore(file);

	    store.save(shop);

	    ShopHandler loadedShop = store.load();

	    loadedShop.markIngredientOut("Coffee Beans");

	    assertTrue(loadedShop.getAvailableMenuItems().isEmpty());
	}
}
