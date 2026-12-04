package edu.metrostate.oodi.brewandbyte.model;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class SerializedShopHandlerStore implements ShopHandlerStore{
private record SavedIngredient(String name, int quantity, int lowInvThreshold) implements Serializable { }
private record SavedMenuItem(String name, BigDecimal price, String status, Map<Ingredient, Integer> ingredients) implements Serializable { } 
private record SavedOrder (Customer customer,String confirmationNumber,List<OrderItem> items, String status,
                 LocalDateTime dateAndTime,LocalDateTime completedAt, BigDecimal subtotal,
                 String note, boolean DiscountType) implements Serializable { }
private record SavedOrderItem(MenuItem menuItem, int quantity, Ingredient milk, String size, Ingredient syrup, BigDecimal associatedPrice) implements Serializable { }
private record SavedCustomer(String loyaltyStatus, String name, String phoneNumber) implements Serializable { }
private record SavedEmployee (String name, String position) implements Serializable { }



private final Path file;

//- Its constructor takes a `java.nio.file.Path` for the file, and keeps it in a `private final` field.
//- `save` turns the shop into the values from step 1 and writes them to the file. `load` reads them back and builds a new shop from them.
//- **Constraint 1: one class knows the file.** No class in `model` but `SerializedShopStore` implements `Serializable` or imports from `java.io`, except `ShopStore`'s one import of `IOException`. Anything you write to the file is a record or class declared inside `SerializedShopStore`, holding only the values from step 1.
//- **Constraint 2: loading builds the shop the way `ShopSetup` does,** with your model's constructors and your facade's methods. No setting fields some other way.
//- **Whatever `ShopSetup` gives the shop that isn't saved, `load` gives it too:** the pricing rule from Week 12, the listeners from Week 11, an empty order queue. Otherwise the shop that opens tomorrow has no discount and no warnings, and nothing tells you. The simplest way: move that part of `ShopSetup` into a `public static` method that takes what's already built, and call it from both `ShopSetup` and `load`.
//- **What you save, and how loading builds the shop, are your call.** In section 2 of the template, one sentence on each: what's in the file, and how loading turns it back into a shop.
//- If your facade has no method that hands out something `save` needs to read (the ingredients and how much is left, usually), add one that passes the job on, like the facade's other reading methods.
//- If a change stops a test compiling, fix the test.

public void save(ShopHandler shop) throws IOException{

}

    // save writes one object, holding everything, to the file:
    //     try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
    //         out.writeObject(savedCatalog);
    //     }


public ShopHandler load() throws IOException{
    return;
}
    // load reads it back:
    //     try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
    //         savedCatalog = (SavedCatalog) in.readObject();
    //     } catch (ClassNotFoundException e) {
    //         throw new IOException(file + " isn't a saved catalog.", e);
    //     }
}   

