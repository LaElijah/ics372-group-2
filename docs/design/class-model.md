# Class Model — Group 2
### ICS372 | Fall 2026
**Members:** Thomas Yang, Abenezer Aregay, Elijah Allotey, Houreratou Bande
**Last updated:** 12/12/2026 — Diagram 

---

## 1 · The Diagram

private final String name;
    private int quantity;
    private final int lowInvThreshold;
    private final Menu menu;
    private final List<LowStockListener> listeners = new ArrayList<>();

```mermaid
classDiagram
	class Ingredient {
	    -String name
	    -int quantity
		-Menu menu
	    -int lowInvThreshold
        +Ingredient(name: String, quantity: int,  lowInvThreshold: int, menu: Menu)
        +addLowStockListener(listener: LowStockListener) void
        +markOut(): List~MenuItem~
	    +hasQuantity(quantity: int) boolean
        +useQuantity(quantity: int) boolean
		+getName() String
		+getQuantity() int
        +getLowInvThreshold() int
		+isLow() boolean
		+restock(amount: int) void
	}
	
	class Employee {
        -String name
	    -String position
        -Sales sales
        -Queue queue
        +Employee(name: String, position: String, sales: Sales, queue: Queue)
	    +completeOrder(order: Order) void
	}
    class DiscountHandler{
        <<interface>>
        getDiscount(subtotal: BigDecimal)
    }
	
	class Customer {
            -boolean loyaltyStatus
			-String name
			-String phoneNumber
            +CustomerCustomer(loyaltyStatus: String,  name: String, phoneNumber: String)
			+checkLoyalty() boolean
        }

    class Order {
        -Customer customer
        -List~OrderItem~ items
        -String confirmationNumber
        -String status
        -LocalDateTime dateAndTime
        -LocalDateTime completedAt
        -BigDecimal subtotal
        -String note
        -DiscountHandler discountHandler
        +Order(customer: Customer, items:List~OrderItem~ , confirmationNumber: String,  status: String,dateAndTime: LocalDateTime,subtotal: BigDecimal, note: String, discountHandler: DiscountHandler)
		+getItems() List~OrderItem~
		+getNote() String
		+getConfirmationNumber() String
		+getStatus() String
		+getDateAndTime() LocalDateTime
		+getTotal() BigDecimal
        +markCompleted() void
        +getCompletedAt() LocalDateTime
		+consumeIngredients() Boolean
        +calculateSubtotal()  BigDecimal
        +calculateTotal()  BigDecimal
        }
            
        class OrderItem {
            -MenuItem menuItem
            -int quantity
            -Ingredient milk
            -String size
            -Ingredient syrup 
            -BigDecimal associatedPrice
            +OrderItem(menuItem: MenuItem, quantity: int,  milk: Ingredient, size: String, syrup: Ingredient,  associatedPrice: BigDecimal)
			+consumeIngredients() Boolean
			+canConsumeIngredients() Boolean
            +getCost() BigDecimal
            +getQuantity() int
			+getMenuItem() MenuItem
			+getMilk() Ingredient
			+getSize() String
			+getSyrup() Ingredient
            +getAssociatedPrice() BigDecimal
        }

        class MenuItem {            
            -String name
            -BigDecimal price
            -String status
			-Map~Ingredient, Integer~ ingredients
            +Menuitem(name: String, price: BigDecimal,  status: String)
			+getName() String
            +getPrice() BigDecimal 
            +getStatus() String
            +checkAvaliabllility() void
			+getIngredients() Map~Ingredient, Integer~
            +updatePrice(newPrice: BigDecimal) void
            +updateName(newName: String) void 
            +isAvailable() boolean
            +markUnavailableIfUses(ingredient: Ingredient) boolean
            +addIngredient(ingredient: Ingredient,amount: int) void
        } 

    class Sales {
        -List~Order~ orders
        +addCompletedOrder(order: Order): void
		+viewDaysSales(menu: Menu) int
    }

    class Queue {
		-List~Order~ pendingOrders
		-List~OrderCompletedListner~ listners
		-List~QueueListner~ queueListners
        +Queue()
        +addOrderCompletedListner(listner: OrderCompletedListner) void
        +addQueueListner(listner: QueueListner)
        +iterator() Iterator~Order~
		+addOrder(order: Order)
        +completeOrder(sales Sale) void
        +displayNextOrder() void
    }

    class Inventory{
        +addIngredient(ingredient: Ingredient) void
        +getIngredient(string: String) Ingredient
        +getIngredients() List~Ingredient~ 
    }
    class LowStockListener {
	    <<interface>>
        +onLowStock(ingredient: Ingredient) void
    }
    class LoyaltyDiscount{
        +getDiscount(subtotal: BigDecimal) BigDecimal 
    }
    class Menu{
        -List~MenuItem~ menuItems
        +Menu(menuItems: List~MenuItem~)
        +getMenuItems() List~MenuItem~ 
        +addItem(name: String, price: BigDecimal, status: String) void
        +changeItemPrice(name: String ,price: BigDecimal ) void
        +getMenuItem(name: String) MenuItem
        +getAvailableMenuItems() List~MenuItem~
    }
    class  OrderCompletedListener {
        <<interface>>
	    +onOrderCompleted(order: Order) void
    }
    class QueueListener {
        <<interface>>
        +onOrderPlaced(queue: Queue) void
        +onOrderCompleted(queue: Queue) void
    }
    class RegularDiscount{
        +getDiscount(subtotal: BigDecimal) BigDecimal
    }
    class SerializedShopStore{
        -Path file
        +SerializedShopStore(file: Path)
        +save(shop: ShopHandler)
        +load() ShopHandler
    }
    class ShopHandler{
        -Menu menu
        -Inventory inventory
        -Queue queue
        +ShopHandler(menu: Menu)
        +addItem(name: String, price: BigDecimal, status: String) void
        +updateItemPrice(name: String ,price: BigDecimal ) void
        +getMenuItems() List~MenuItem~
        +getAvailableMenuItems() List~MenuItem~
        +addIngredient(ingredient: Ingredient) void
        +getIngredient(string: String) Ingredient
        +getQueue() Queue
        +getMenu() Menu
        +addIngredientToItem(itemName: String,ingredientName: String, amount: int) void
        +markIngredientOut(ingredientName : String) void
        +restockIngredient(ingredientName: String , amount: int) void
    }

    class ShopSetup{
        +buildMenu(): Menu
        +configureShop(ShopHandler shop): void
        +buildShop(): ShopHandler
        +configureQueue(ShopHandler shop): void
        
    }

    class ShopStore{
        <<interface>>
        +save(shop: ShopHandler) void
        +load() Shophandler
    }

    class BaristaScreen{
        +onOrderPlaced(queue: Queue) void
        +onOrderCompleted(queue: Queue) void
        -displayQueue(queue: Queue) void
    }
    class ManagerWarnings{
        +onLowStock(ingredient: Ingredient)
    }
    class PickupBoard{
        +onOrderCompleted(queue: Queue) void        
    }



    Iterable~Order~ <|.. Queue
    OrderCompletedListener <|.. Queue
    QueueListener <|.. Queue
    LowStockListener <|.. Ingredient
    QueueListener <|.. BaristaScreen
    LowStockListener <|.. ManagerWarnings
    OrderCompletedListener <|.. PickupBoard
    ShopStore <|..  SerializedShopStore
    DiscountHandler <|..  LoyaltyDiscount
    DiscountHandler <|..  RegularDiscount
    


    Customer "1" --> "0..*" Order : places
    Order "1" *-- "1..*" OrderItem : contains
    OrderItem "0..*" --> "1" MenuItem : represents
    MenuItem "0..*" --> "0..*" Ingredients : uses
    Employee "1" --> "0..*" Order : prepares
    Queue "1" o-- "0..*" Order : tracks pending orders
    Ingredients ..> MenuItem : checks affected items
    Sales ..> Order : reads completed orders
    Sales ..> OrderItem : counts quantities
    Sales ..> MenuItem : identifies menu items

    ShopSetup "1" --> "0..*" Customer : creates
    ShopSetup "1" --> "0..*" MenuItem : creates
    ShopSetup "1" --> "0..*" Order : creates
    ShopSetup "1" --> "0..*" OrderItem : creates
    ShopSetup "1" --> "1" Queue : creates
    ShopSetup "1" --> "1" Sales : creates
    ShopSetup "1" --> "1" Inventory : creates
    ShopSetup "1" --> "0..*" Ingredients : creates
    ShopSetup "1" --> "0..*" ShopHandler : creates
```
---

## 2 · The Classes

### Customer

**Responsibility:** Responsible for storing customer information and loyalty status.

**Traces to:** Customer

**Kind:** Concrete class - Represents a customer with their own information and loyalty status.

**Fields:** loyaltyStatus: boolean | name: String | phoneNumber: String

**Methods:** No method currently defined.

### Order

**Responsibility:** Responsible for managing the state and contents of a customer's order

**Traces to:** Order

**Kind:** Concrete class - Represents an individual order placed by a customer

**Fields:** customer: Customer | items: List<OrderItem> | confirmationNumber: String | status: String | dateAndTime: LocalDateTime | total: BigDecimal | note: String

**Methods:** addItem(item: OrderItem): void - adds an item to the order | removeItem(item: OrderItem): void - removes an item from the order | calculateTotal(): BigDecimal - calculates the total cost of the order.

### OrderItem

**Responsibility:** Responsible for storing the details, customizations, and associated price of a menu item within an order

**Traces to:** OrderItem

**Kind:** Concrete class - Represents a menu item configured for a specific order, including its selected options and quantity

**Fields:** quantity: int | milk: String | size: String | syrup: String | associatedPrice: BigDecimal

**Methods:** calculateSubTotal(): BigDecimal - calculates the subtotal for this order item based on its associated price and quantity | getCost(): BigDecimal - returns the associated price of the configured item

### MenuItem

**Responsibility:** Responsible for storing and managing the information and availability of a menu item

**Traces to:** MenuItem

**Kind:** Concrete class - Represents a specific item offered on the coffee shop's menu

**Fields:** name: String | price: BigDecimal | status: String

**Methods:** updatePrice(newPrice: BigDecimal): boolean - updates the item's menu price | updateName(newName: String): boolean - updates the item's name | setAvailable(available: boolean): void - changes whether the item is available | isAvailable(): boolean - returns whether the item is available for purchase | getChoices(): List<String> - returns the ingredients used by the item 

### Ingredients

**Responsibility:** Responsible for storing and managing the ingredient inventory information

**Traces to:** Ingredients

**Kind:** Concrete class - Represents an ingredient whose quantity can be tracked and updated

**Fields:** name: String | quantity: int | lowInvThreshold: int

**Methods:** addQuantity(amount: int): void - increases the available quantity when inventory is restocked | useQuantity(amount: int): void - decreases the available quantity when inventory is used | isAvailable(): boolean - checks whether the ingredient has stock available

### Employee

**Responsibility:** Responsible for completing customer orders

**Traces to:** Employee

**Kind:** Concrete class - Represents an employee who interacts with orders

**Fields:** name: String | position: String

**Methods:** viewOrder(order: Order): void - allows the employee to view an order's details | completeOrder(order: Order): void - marks an order as completed

### ShopSetup
**Responsibility:** Responsible for creating the inital shop objects

**Traces to:** technical - no object of own yet used to create

**Kind:** Concrete class - has to be used directly 

**Fields:** none

**Methods:** buildMenu(): Menu - create menu |configureShop(ShopHandler shop): void - add lowstock listner to ingredients | buildShop(): ShopHandler - create inital fascade| configureQueue(ShopHandler shop): void - give queue listners

### Sales

**Responsibility:** Responsible for holding completed orders and totaling day sales

**Traces to:** Sales

**Kind:** Concrete class -  Sales object preforms tasks

**Fields:** orders: List<Order> 

**Methods:** addCompletedOrder(order: Order): void | viewDaysSales(menu: Menu) int

---

## 3 · The Mapping

**Domain entity to class:**

| Domain entity | Becomes | Why |
|---|---|---|
| Customer | Customer | Stores customer information and loyalty status |
| Order| Order | Represents an order and manages its content, status, and total |
| OrderItem | OrderItem | Stores the quantity, customizations, and associated price of an item within an order |
| MenuItem | MenuItem | Represents a product offered on the menu, including its current price and availability |
| Ingredients | Ingredients | Tracks ingredient quantities and availability |
| Employee | Employee | Represents an employee who views and completes orders |

**Classes with no domain entity behind them:**

| Class | Technical reason |
|---|---|
| None Currently | All classes in the design traces to an domain entity |

**Domain entities that became no class at all:**

| Entity | Where it went instead |
|---|---|
| None | All domain entities have a corresponding class |


---

## 4 · Decisions Worth Defending


### Storing the associated price in OrderItem

**What we did:** We gave OrderItem an associatedPrice field to store the price of the configured item in that specific order. MenuItem will retain the current menu price, while OrderItem perserves the price associated with the order item

**What we chose against:** We chose not to rely only on the MenuItem's price when determining the price of an existing order item

**Why:** The menu price and the associated price serve different purposes. Keeping associated price on OrderItem allows the order item to keep its own price rather than depending on later menu price changes

**What would change our minds:** If certain requirements like existing orders must always use the latest menu price were to show up then we would need to reconsider how and when OrderItem's associated price is updated.
