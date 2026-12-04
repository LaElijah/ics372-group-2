package edu.metrostate.oodi.brewandbyte.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class SerializedShopHandlerStore implements ShopHandlerStore{
private record SavedIngredient(String name, int quantity, int lowInvThreshold) implements Serializable { }
private record SavedMenuItem(String name, BigDecimal price, String status) implements Serializable { }
private record SavedOrder (Customer customer,String confirmationNumber, String status,
                 LocalDateTime dateAndTime, BigDecimal subtotal,
                 String note)
private record SavedOrderItem
private record SavedCustomer
private record SavedEmployee
    private final Path file;

    // save writes one object, holding everything, to the file:
    //     try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
    //         out.writeObject(savedCatalog);
    //     }

    // load reads it back:
    //     try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
    //         savedCatalog = (SavedCatalog) in.readObject();
    //     } catch (ClassNotFoundException e) {
    //         throw new IOException(file + " isn't a saved catalog.", e);
    //     }
}   
}
