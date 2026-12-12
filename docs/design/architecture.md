# Architecture — 2
### ICS372 | Fall 2026
**Members:** Thomas Yang, Abenezer Aregay, Elijah Allotey, Houreratou Bande
**Last updated:** 12/11/26 — Section 4 and 5

---

## 1 · Package Structure

brewandbyte
```
edu.metrostate.oodi.brewandbyte/
    Model/          Customer.java, DiscountHandler.java, Employee.java, Ingredient.java, Inventory.java, LowStockListener.java, LoyaltyDiscount.java, Menu.java, MenuItem.java, Order.java, OrderCompletedListener.java,  OrderItem.java,  Queue.java, QueueListener.java, RegularDiscount.java, Sales.java, SerializedShopStore.java, ShopHandler.java, ShopSetup.java, ShopStore.java



edu.metrostate.oodi.brewandbyte/
    View/          BaristaScreen.java, ManagerWarnings.java, PickupBoard.java



edu.metrostate.oodi.brewandbyte/
    Controller/          BrewAndByteController.java, ManagerController.java

edu.metrostate.oodi/
    brewandbyte/        Launcher.java, BrewAndByteApplication.java

    import javafx.application.Application;



```



---

## 2 · Layering Rules

| Layer | May know about | May not know about |
|---|---|---|
| Model | Coffee shop data, rules and listeners| Views/ Anything outside Model |
| View | What its given to show from model|  Anything more than given |
| Controller | MenuItems and ShopHandler(Fascade) as well as the buttons its given | Rules of classes|

**Rules we are holding ourselves to:**

- No class in the model package except ShopSetup imports anything from the view or controller package.
- Every Class besides Application and Launcher sit in MVC 
- Every class in controller imports nothing from model except ShopHandler and the classes ShopHandler hands back.
- No class outside model has an if or a calculation that keeps a rule about the business.
- No class in model but SerializedShopStore implements Serializable or imports from java.io, except ShopStore's import of IOException.
- Loading builds the shop with the model's constructors and ShopHandlers's methods, so every rule runs.



---


## 3 · Persistence

**Format:** Saved shop that holds the list of saved ingredients and menu items

```json
{ 
"SavedShop":{
    "SavedIngredients":[    ],
    "SavedMenuItems":[     ]
  }
}
```

**What gets saved:** Ingredients and menu items, Views, listeners and queue get rebuilt

**When:** On exit 

**Who owns it:** SerializedShopStore reads and writes, but is reached by the BrewandByteApplication 

---

## 4 · Shared State

*Anything more than one part of the application needs to reach, and how it reaches it.*

| What | Who needs it | How they get to it | Why this way |
|---|---|---|---|
| ShopHandler | ManagerController | start in BrewAndByteApplication | Its what was chosen to have both controllers set up |

---

## 5 · Architectural Decisions

*Decisions that constrain the whole application. Repeat this block.*

### Fascade

**What we did:** We choose to make ShopHandler our Fascade with menu, inventory and queue

**What we chose against:** A fascade of more classes such as Order, Employee, Customer, OrderItem, Ingredien

**Why:** With the three we have and passing whats needed through paramaters our fascade is simplier and does the job

**What it costs:** Some methods hold more logic than simply calling what you need with parameters


### Adapter

**What we did:** Our serialized shop consists of a saved list of ingredients and menu items

**What we chose against:** adding saved order, orderitem, customer and employee

**Why:** While other more developed systems would likely take orders, customers and employees to remember we pushed that back because it was uneeded for the current expected outcome of the course
**What it costs:** It makes setup take more lines since it has to set up everything each time instead of load it



