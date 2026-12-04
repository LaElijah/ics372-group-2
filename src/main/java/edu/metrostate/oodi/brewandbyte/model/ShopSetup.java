package edu.metrostate.oodi.brewandbyte.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import edu.metrostate.oodi.brewandbyte.view.ManagerWarnings;
import edu.metrostate.oodi.brewandbyte.view.PickupBoard;
import edu.metrostate.oodi.brewandbyte.view.BaristaScreen;


public class ShopSetup {

	public static void main(String[] args) {
	    ShopHandler shop = buildShop();

	    Customer customer = new Customer("Member", "Customer", "555-0100");

	    DiscountHandler discountHandler;
	    if (customer.checkLoyalty()) {
	        discountHandler = new LoyaltyDiscount();
	    } else {
	        discountHandler = new RegularDiscount();
	    }

	    MenuItem coffee = shop.getMenuItems().get(0);
	    MenuItem latte = shop.getMenuItems().get(1);

	    OrderItem coffeeItem = new OrderItem(coffee, 1, null, "Medium", null,
	        new BigDecimal("3.00"));

	    OrderItem latteItem = new OrderItem(latte, 1, shop.getIngredient("Oat Milk"), "large",
	        shop.getIngredient("Vanilla Syrup"), new BigDecimal("4.00"));

	    List<OrderItem> orderItems = Arrays.asList(coffeeItem, latteItem);

	    Order order = new Order(customer, orderItems, "1001", "pending", LocalDateTime.now(),
	        new BigDecimal("7.00"), "", discountHandler);

	    Queue queue = shop.getQueue();
	    queue.addOrder(order);

	    Sales sales = new Sales();
	    Employee employee = new Employee("Employee", "Barista", sales, queue);
	    employee.completeOrder(order);

	    sales.viewDaysSales(shop.getMenu());

	    System.out.println("Brew & Byte is set up");
	}
    
    public static Menu buildMenu() {
    	MenuItem coffee = new MenuItem("Coffee", new BigDecimal("3.00"), "Available");
        MenuItem latte = new MenuItem("Latte", new BigDecimal("4.00"), "Available");
        
        List<MenuItem> menuItems = Arrays.asList(coffee, latte);
        Menu menu = new Menu(menuItems);
        return menu;
    }
    
    public static void configureShop(ShopHandler shop) {
        ManagerWarnings managerWarnings = new ManagerWarnings();

        for (Ingredient ingredient : shop.getIngredients()) {
            ingredient.addLowStockListener(managerWarnings);
        }
        
        configureQueue(shop);
    }
    
    public static ShopHandler buildShop() {
        Menu menu = buildMenu();
        Inventory inventory = new Inventory();

        inventory.addIngredient(new Ingredient("Coffee Beans", 100, 10, menu));
        inventory.addIngredient(new Ingredient("Espresso", 100, 10, menu));
        inventory.addIngredient(new Ingredient("Regular Milk", 100, 10, menu));
        inventory.addIngredient(new Ingredient("Oat Milk", 100, 10, menu));
        inventory.addIngredient(new Ingredient("Vanilla Syrup", 100, 10, menu));

        ShopHandler shop = new ShopHandler(menu, inventory);

        shop.addIngredientToItem("Coffee", "Coffee Beans", 1);
        shop.addIngredientToItem("Latte", "Espresso", 1);

        configureShop(shop);

        return shop;
    }
    
    public static void configureQueue(ShopHandler shop) {
        Queue queue = shop.getQueue();

        PickupBoard pickupBoard = new PickupBoard();
        queue.addOrderCompletedListener(pickupBoard);

        BaristaScreen baristaScreen = new BaristaScreen();
        queue.addQueueListener(baristaScreen);
    }
}

