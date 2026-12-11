# Architecture — 2
### ICS372 | Fall 2026
**Members:** Thomas Yang, Abenezer Aregay, Elijah Allotey, Houreratou Bande
**Last updated:** 12/10/26 — Section 1

---

*This file lives at `docs/design/architecture.md` and begins in the Week 11 reconciliation, when the code has a `model` package, a `view` package, and a rule between them. It is a **living document**.*

*It holds the decisions that are true of the whole application rather than of any one class: where code lives, what is allowed to know about what, and how data gets in and out.*

*Delete every italic instruction and every bracketed placeholder before you commit.*

---

## 1 · Package Structure

*Where things live and what belongs in each package. One line per package.*

```
edu.metrostate.oodi.brewandbyte/
    Model/          Customer.java, DiscountHandler.java, Employee.java, Ingredient.java, Inventory.java, LowStockListener.java, LoyaltyDiscount.java, Menu.java, MenuItem.java, Order.java, OrderCompletedListener.java,  OrderItem.java,  Queue.java, QueueListener.java, RegularDiscount.java, Sales.java, SerializedShopStore.java, ShopHandler.java, ShopSetup.java, ShopStore.java
``````
edu.metrostate.oodi.brewandbyte/
    View/          BaristaScreen.java, ManagerWarnings.java, PickupBoard.java
``````
edu.metrostate.oodi.brewandbyte/
    Controller/          BrewAndByteController.java, ManagerController.java
```

*Renaming packages mid-project breaks imports across the whole codebase. Changes to this section are a group decision and land in one coordinated commit.*

---

## 2 · Layering Rules

*What each layer is allowed to know about. These are rules you are choosing to hold yourselves to, and you will audit against them later in the term — so state them in a form that can actually be checked.*

| Layer | May know about | May not know about |
|---|---|---|
| Model | | |
| View | | |
| Controller | | |

**Rules we are holding ourselves to:**

- [e.g. "No class in the model package imports anything from the view package."]

---

## 3 · Persistence

**Format:** [what the file looks like, with a short example]

```json
{ }
```

**What gets saved:** [which state persists, and which is rebuilt at startup]

**When:** [on exit, on change, both]

**Who owns it:** [which class reads and writes, and how the rest of the application reaches it]

---

## 4 · Shared State

*Anything more than one part of the application needs to reach, and how it reaches it.*

| What | Who needs it | How they get to it | Why this way |
|---|---|---|---|

---

## 5 · Architectural Decisions

*Decisions that constrain the whole application. Repeat this block.*

### [The decision]

**What we did:** [one or two sentences]

**What we chose against:** [the alternative, stated fairly]

**Why:** [what drove it]

**What it costs:** [every architectural decision costs something — name it]
