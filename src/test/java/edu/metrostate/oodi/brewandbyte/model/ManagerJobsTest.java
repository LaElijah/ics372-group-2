
package edu.metrostate.oodi.brewandbyte.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ManagerJobsTest {

    private ShopHandler createShopWithMilk() {
        Menu menu = new Menu(List.of());
        ShopHandler shop = new ShopHandler(menu);

        shop.addIngredient(new Ingredient("Regular Milk", 20, 5, menu));

        return shop;
    }

    @Test
    void addsAnItemToTheMenu() {
        Menu menu = new Menu(List.of());
        ShopHandler shop = new ShopHandler(menu);

        shop.addItem("Coffee", new BigDecimal("4.50"), "Available");

        assertEquals(1, shop.getMenuItems().size());
        assertEquals("Coffee", shop.getMenuItems().get(0).getName());
        assertEquals(new BigDecimal("4.50"),
                     shop.getMenuItems().get(0).getPrice());
    }

    @Test
    void changesAnItemPrice() {
        ShopHandler shop = createShopWithMilk();
        shop.addItem("Coffee", new BigDecimal("4.50"), "Available");

        shop.updateItemPrice("Coffee", new BigDecimal("5.50"));

        assertEquals(new BigDecimal("5.50"),
                     shop.getMenuItems().get(0).getPrice());
    }

    @Test
    void refusesAPriceOfZero() {
        ShopHandler shop = createShopWithMilk();

        assertThrows(IllegalArgumentException.class, () ->
            shop.addItem("Coffee", BigDecimal.ZERO, "Available")
        );

        assertTrue(shop.getMenuItems().isEmpty());
    }

    @Test
    void refusesANegativePrice() {
        ShopHandler shop = createShopWithMilk();

        assertThrows(IllegalArgumentException.class, () ->
            shop.addItem("Coffee", new BigDecimal("-2.00"), "Available")
        );
    }

    @Test
    void refusesADuplicateItemName() {
        ShopHandler shop = createShopWithMilk();
        shop.addItem("Coffee", new BigDecimal("4.50"), "Available");

        assertThrows(IllegalArgumentException.class, () ->
            shop.addItem("Coffee", new BigDecimal("5.00"), "Available")
        );

        assertEquals(1, shop.getMenuItems().size());
    }

    @Test
    void restocksAnIngredient() {
        ShopHandler shop = createShopWithMilk();

        shop.restockIngredient("Regular Milk", 10);

        assertEquals(30, shop.getIngredient("Regular Milk").getQuantity());
    }

    @Test
    void refusesARestockOfZero() {
        ShopHandler shop = createShopWithMilk();

        assertThrows(IllegalArgumentException.class, () ->
            shop.restockIngredient("Regular Milk", 0)
        );

        assertEquals(20, shop.getIngredient("Regular Milk").getQuantity());
    }

    @Test
    void refusesANegativeRestock() {
        ShopHandler shop = createShopWithMilk();

        assertThrows(IllegalArgumentException.class, () ->
            shop.restockIngredient("Regular Milk", -5)
        );

        assertEquals(20, shop.getIngredient("Regular Milk").getQuantity());
    }

    @Test
    void refusesARestockOfAnUnknownIngredient() {
        ShopHandler shop = createShopWithMilk();

        assertThrows(IllegalArgumentException.class, () ->
            shop.restockIngredient("Chocolate", 10)
        );
    }
    
    @Test
    void refusesChangingPriceToZero() {
        ShopHandler shop = createShopWithMilk();
        shop.addItem("Coffee", new BigDecimal("4.50"), "Available");

        assertThrows(IllegalArgumentException.class, () ->
            shop.updateItemPrice("Coffee", BigDecimal.ZERO)
        );
    }
    
    @Test
    void refusesChangingPriceToNegative() {
        ShopHandler shop = createShopWithMilk();
        shop.addItem("Coffee", new BigDecimal("4.50"), "Available");

        assertThrows(IllegalArgumentException.class, () ->
            shop.updateItemPrice("Coffee", new BigDecimal("-2.00"))
        );
    }
}
