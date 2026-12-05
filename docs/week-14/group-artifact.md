# Group Artifact - Week 14
**Group:** 2
**Members present:** Elijah Allotey, Thomas Yang, Abenezer Aregay, Houreratou Bande
**Date:** 12/3/2026


---

## 1. Tonight's Prompt

**30 minutes, then 10 more after the checkpoint.** Commit `docs/week-14/group-artifact.md` and your code.

## Checklist

Read this aloud in your room and check every box before you commit. **14 of tonight's 20 group points.** The other 6 are in the second handout, after the break.

- [x] Step 1 has a row for each kind of thing you save, and a `Not saved tonight:` line **(2 pts)**
- [x] Step 2: `ShopStore` and `SerializedShopStore` are in `model`; no other class in `model` implements `Serializable` or imports from `java.io`; loading builds the shop with your constructors and your facade's methods; section 2 has one sentence on what you save and one on how loading builds the shop **(6 pts)**
- [x] Step 3: `ShopStoreTest` has both test methods, and step 3 has the last line of `./gradlew test` **(2 pts)**
- [ ] Sections 2 to 4 of the template say how you got here, where you disagreed, and what you're not sure about **(4 pts)**
- [x] Committed: `docs/week-14/group-artifact.md` and everything in `src/` **(required: nothing is graded without it)**

---

The case paid for saving its model's objects as they were. Now save the shop the better way in **your own code**, for this requirement:

- **1.3** Nothing should ever get lost. If the power goes out I need everything back when it comes on.

Tonight covers the menu and the stock. Orders and everything else wait.

Copy the steps below into **section 1 of your group artifact** and put each deliverable under the step that asked for it. Wherever this says `Shop`, use your facade's name.

**Running commands.** Commands in this handout run in IntelliJ's terminal (**View > Tool Windows > Terminal**), which starts in your project folder. They're written the Mac way. On Windows in PowerShell, IntelliJ's default, type `.\gradlew` where this says `./gradlew`. Windows has no `grep`: use IntelliJ's **Edit > Find > Find in Files** instead.

**Before step 1: does it compile?** Run `./gradlew test`. If it fails, fixing it is your group's first job tonight. Read the **first** error, not the last. Nothing goes under this heading in your artifact.

**Step 1: What gets saved.** For the shop to open tomorrow the way it closed tonight, what does the file have to hold? One row for each kind of thing you save, in a table with exactly these three columns. The example row is from the library and shows only the shape.

| Saved | The values saved for each one | Where the adapter reads them |
|---|---|---|
| Ingredient | name, quantity, lowInvThreshold | shop.getIngredients(): getName(), getQuantity(), getLowInvThreshold() |
| MenuItem | name, price, status, ingredients | shop.getMenuItems(): getName(), getPrice(), getStatus(), getIngredients() |

- **Saved** is a class in your model. You need at least a row for your menu item class and a row for your ingredient class.
- **The values saved for each one** is every value your code needs to build that object again: whatever its constructor takes, plus anything that changes after it's built (like how much of an ingredient is left). Names, numbers, `true` or `false`, and lists of those. Never one of your model's objects: a menu item's ingredients are saved as their names.
- **Where the adapter reads them** is the facade method that hands the objects out, then each method that reads a value. If your facade has no method for something you need, write `none yet` and add it in step 2.

Under the table, one line in this shape, listing what your shop holds that you're not saving tonight (orders, listeners, a pricing rule, anything else), or `none`:

```
Not saved tonight: Orders, OrderItems, Customers, Employees, Completed Sales, Queue Contents, Low Stock Listeners, Queue Listeners, DiscountHandler Object, Ingredient to Menu relationship, Menu, Inventory, ShopHandler, Queue

```

**Step 2: The store and its adapter.** In `src/main/java/edu/metrostate/oodi/brewandbyte/model/`:

The file saves the names, quantities, low inventory threshold of ingredients, menu item names, prices, status, and ingredient requirements. Loading reads the saved records, creates new Ingredients and MenuItem objects using their constructors and the ShopHandler facade, reconnects menu items to ingredients by name, calls ShopSetup.configureShop to restore listeners and an empty queue

**(a) The interface.** Create `ShopStore.java` with exactly this, changing `Shop` to your facade's name:

```java
package edu.metrostate.oodi.brewandbyte.model;

import java.io.IOException;

public interface ShopStore {
    void save(Shop shop) throws IOException;

    Shop load() throws IOException;
}
```

**(b) The adapter.** Create `SerializedShopStore.java`, a class that implements `ShopStore` with Java's `ObjectOutputStream` and `ObjectInputStream`:

- Its constructor takes a `java.nio.file.Path` for the file, and keeps it in a `private final` field.
- `save` turns the shop into the values from step 1 and writes them to the file. `load` reads them back and builds a new shop from them.
- **Constraint 1: one class knows the file.** No class in `model` but `SerializedShopStore` implements `Serializable` or imports from `java.io`, except `ShopStore`'s one import of `IOException`. Anything you write to the file is a record or class declared inside `SerializedShopStore`, holding only the values from step 1.
- **Constraint 2: loading builds the shop the way `ShopSetup` does,** with your model's constructors and your facade's methods. No setting fields some other way.
- **Whatever `ShopSetup` gives the shop that isn't saved, `load` gives it too:** the pricing rule from Week 12, the listeners from Week 11, an empty order queue. Otherwise the shop that opens tomorrow has no discount and no warnings, and nothing tells you. The simplest way: move that part of `ShopSetup` into a `public static` method that takes what's already built, and call it from both `ShopSetup` and `load`.
- **What you save, and how loading builds the shop, are your call.** In section 2 of the template, one sentence on each: what's in the file, and how loading turns it back into a shop.
- If your facade has no method that hands out something `save` needs to read (the ingredients and how much is left, usually), add one that passes the job on, like the facade's other reading methods.
- If a change stops a test compiling, fix the test.
- Leave `BrewAndByteApplication` and the JavaFX files alone until after the break.

Here are the pieces you need, from the library. They show the Java, not your design.

```java
public class SerializedLibraryStore implements LibraryStore {
    private record SavedBook(String title, String callNumber, int copies) implements Serializable { }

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
```

- A `record` is a class that holds the values it's built with, and nothing else. `SavedBook` has a constructor `new SavedBook(title, callNumber, copies)` and reading methods `title()`, `callNumber()` and `copies()`. `implements Serializable` is what lets it be written to a file.
- `try (...)` closes the file when the block ends, even if something throws.
- `ArrayList` and `List.copyOf` both give lists that can be saved, as long as what's in them can be.
- The imports: `java.io.IOException`, `java.io.ObjectInputStream`, `java.io.ObjectOutputStream`, `java.io.Serializable`, `java.nio.file.Files` and `java.nio.file.Path`.

**Step 3: The test.** In `src/test/java/edu/metrostate/oodi/brewandbyte/model/ShopStoreTest.java`, two test methods. Each one builds its own shop: its own ingredients, one menu item that uses two of them, added through your facade. Here's the shape of a test that gets a folder of its own, from the library:

```java
@Test
void theCatalogComesBackAfterASave(@TempDir Path folder) throws IOException {
    LibraryStore store = new SerializedLibraryStore(folder.resolve("library.ser"));
    // build a library, store.save(it), then check what store.load() hands back
}
```

`@TempDir` is imported from `org.junit.jupiter.api.io.TempDir`. JUnit makes a new empty folder for each test that asks for one, and deletes it afterward.

- `theMenuComesBackAfterASave()`: saves the shop with a `SerializedShopStore`, loads it, and checks that the loaded shop's menu has an item with that name and that price.
- `anIngredientMarkedOutAfterLoadingTakesItsItemsOff()`: saves the shop, loads it, marks one of the item's ingredients out through the loaded shop's facade, and checks that the loaded shop no longer offers the item (requirement 3.6). If your facade has no job for marking an ingredient out, or for handing out only what's available, add it, passing the job on.
- Both tests hold the store in a variable of type `ShopStore`. No test uses anything `ShopSetup` builds, or a file outside its `@TempDir`.

Run `./gradlew test`. Under step 3, paste the last line of its output in a code block. If it fails and you're out of time, paste the first error and one sentence on what it means.

BUILD SUCCESSFUL in 717ms

Commit and push the artifact and the code together.

---
**25 minutes.** Same file, second commit: `docs/week-14/group-artifact.md` and your code.

Tonight ends with an application that keeps what the manager did: close it, open it again, and the menu and the stock are the way you left them.

## Checklist

Work down this list in order and check every box before you commit. **6 of tonight's 20 group points.**

**Item 1: What the regroup showed (1 pt)**
- [X] Item 1 names each of rules 1 to 4 that your code broke, where, and what you changed, or says `none`

**Item 2: Save on close, load on open (4 pts)**
- [X] (a) `BrewAndByteApplication` has the two fields and the constant
- [X] (b) `start` loads the shop when the file exists, and builds it with `ShopSetup` when it doesn't
- [X] (c) `BrewAndByteApplication` has a `stop` method that saves the shop
- [X] (d) `.gitignore` has the line `brew-and-byte.ser`
- [X] The test below works: an item added in the manager's window is still there after closing the application and opening it again
- [X] `./gradlew test` ends with `BUILD SUCCESSFUL`, and its last line is pasted under item 2
- [X] Item 2 names everyone in the group who has done the test below on their own computer

**Item 3: What knows the file (1 pt)**
- [X] Item 3 lists every file the search prints, and your step 1 (c) answer from the sketch under them

**Committed (required: nothing is graded without it)**
- [X] Everything new is under `### After the regroup`, committed and pushed with your code

---

**One person drives.** The driver shares their screen and types; everyone else reads along, catches mistakes and looks things up. Commands are written the Mac way; Week 12's Ready to Build On handout has the Windows forms and IntelliJ's Gradle window.

Don't start a new file or delete your first version's work. Put everything new under this heading at the very end of section 1:

### After the regroup

**The rules from tonight:**

1. **A saved file holds names and numbers,** never your model's objects.
2. **One class knows the file:** the adapter, behind an interface the model owns. No other model class implements `Serializable`.
3. **Loading builds the shop the way `ShopSetup` does,** through your constructors and your facade, so every rule runs.
4. **Loading builds each ingredient once,** and every item that uses it gets that one.
5. **Any `ShopStore` gives back what it was handed.** The test checks it.
6. **One shop: loaded when the application opens, saved when it closes.** A file that won't load stops the application. It never gets saved over.

**Item 1: What the regroup showed.** For each of rules 1 to 4 that your code broke, one bullet: where, and what you changed. If none, write `none`. Keep this short.

none

**Item 2: Save on close, load on open.** Four edits, in order. Use your own name wherever this says `Shop` (your facade). Everything here is in `src/main/java/edu/metrostate/oodi/brewandbyte/BrewAndByteApplication.java` except (d).

BUILD SUCCESSFUL in 617ms

**(a) Two fields and a constant.** At the top of the class, above `start`, add these lines:

```java
    private static final Path SAVE_FILE = Path.of("brew-and-byte.ser");

    private final ShopStore store = new SerializedShopStore(SAVE_FILE);
    private Shop shop;
```

Import `java.nio.file.Path` and `java.nio.file.Files`, and `ShopStore` and `SerializedShopStore` from `model`. `brew-and-byte.ser` is created in your project folder, beside `build.gradle.kts`.

**(b) Load when there's a file.** The first line of `start` is `Shop shop = ShopSetup.buildShop();` from Week 13, or the line that builds your facade if yours looks different. Replace that one line with this:

```java
        if (Files.exists(SAVE_FILE)) {
            shop = store.load();
        } else {
            shop = ShopSetup.buildShop();
        }
```

The rest of `start` stays as it is: it still hands `shop` to both controllers. There's no `catch` here on purpose. If the file is there and won't load, the application stops with the error. Opening with `ShopSetup`'s menu instead would look fine until closing, when `stop` would save that menu over the owner's.

**(c) Save when it closes.** Add this method under `start`:

```java
    @Override
    public void stop() throws IOException {
        if (shop != null) {
            store.save(shop);
        }
    }
```

JavaFX calls `stop` once, when the application closes, which happens when its last window closes.

**(d) Keep the file out of git.** Open `.gitignore` in your project folder and add this line at the end:

```
brew-and-byte.ser
```

The saved shop belongs to whoever ran the application, not to the repo.

**The test.** Run `./gradlew run`, then:

1. In the manager's window, add an item with a new name and a price. It appears in the manager's list.
2. Close **both windows** with their close buttons. Don't use IntelliJ's red stop square or `Ctrl+C`: they end Java without running `stop`, so nothing is saved.
3. Run `./gradlew run` again. The item you added is in both windows.
4. Anything you can see working before closing still works after opening again: a low-stock warning, the loyalty discount, anything else `ShopSetup` sets up.

If you've done Restock from the Week 13 reconciliation, restock something before closing too, and check its new amount after opening again, if any window shows it.

Run `./gradlew test`. Under item 2, paste its last line in a code block.

**Last: everyone runs it.** Commit and push. Then everyone in the group runs `git pull` and does the test on their own computer. Each computer gets its own `brew-and-byte.ser`, so the first run on each one opens with `ShopSetup`'s menu. The driver lists the names of everyone whose item came back under item 2, then commits and pushes once more. Anyone whose didn't puts the first line of their error in section 4 of the template.

Thomas Yang, Abenezer Aregay,

**Item 3: What knows the file.** On a Mac or Linux, run this from your project folder:

```
grep -rln --include=*.java -E "Serializable|import java\.io" src/main/java/edu/metrostate/oodi/brewandbyte/model
```

On Windows, use **Edit > Find > Find in Files** with the regular expression option on, the text `Serializable|import java\.io`, and **Directory** set to your `model` folder.

List every file it finds, one per line. Under them, copy your step 1 (c) answer from your own sketch, in this shape: `The case: 4 of 5`.

ShopStore.java
SerializedShopStore.java

---

## If It Doesn't Run

Find the first line of the error, then find it here.

| What you see | What it means | What to do |
|---|---|---|
| `variable shop is already defined` | `start` still declares its own `shop` | Step (b): the whole `Shop shop = ShopSetup.buildShop();` line is replaced, `Shop` included |
| `cannot find symbol` naming `Files`, `Path`, `ShopStore` or `SerializedShopStore` | A missing import | Click the red name and let IntelliJ add the import |
| `NoSuchFileException` when opening | `load` ran with no file | Step (b): the `if` checks `Files.exists(SAVE_FILE)` first |
| `InvalidClassException`, `ClassCastException`, `StreamCorruptedException` or `EOFException` when opening | The file was saved by an earlier version of your adapter, or saving was cut off | Delete `brew-and-byte.ser` from your project folder and run again |
| `NotSerializableException` when closing | Something in the file isn't a record or class inside `SerializedShopStore` | Rule 1: save that object's names and numbers instead. Then delete `brew-and-byte.ser` |
| `IllegalArgumentException` when opening, with one of your own messages | The file holds something one of your rules refuses | Read the message. The file was saved by a version with a bug: fix the bug, delete `brew-and-byte.ser`, and run again |
| The item is gone after opening again, and there's no error | The application was ended without running `stop` | Close both windows with their close buttons, not IntelliJ's stop square |
| The item is gone after opening again, and `brew-and-byte.ser` isn't in the project folder | `stop` isn't being called, or isn't saving | Check that `stop` has `@Override` and is spelled exactly `stop`, inside `BrewAndByteApplication` |
| After opening again, a warning, the discount, or something else `ShopSetup` sets up has stopped working | `load` builds the menu and the stock but not what `ShopSetup` adds to them | Step 2 of the build handout: move that part of `ShopSetup` into a method, and call it from `load` too |
| `JavaFX runtime components are missing` | You started `BrewAndByteApplication` directly | Start `Launcher`, or use `./gradlew run` |
| Nothing happens, no error (Mac) | The windows opened behind IntelliJ | Look for a Java icon in the Dock |

**Stuck for ten minutes on the same error?** Paste its first line in the main room's chat with your group number.


2. How We Got Here 

We looked at what we wanted to save first. It took a while to decide what we needed to save now and what we can decide to save possibly later. The three we decided on were the Ingredients, Menu Item and Shop. A majority of the time and work went to setting up the serialize shop and making sure our methods connect properly. We added proper getters for Shop Handler so that the save function can have access to necessary data. We made changes to menu, inventory and ingredients objects to make methods or tweak methods so that they function with the serialized shop. 

 

3. Where We Disagreed 

We had no major disagreements.  We simply focused on the most important items to save and worked on that today. We should decide what other objects need to be saved.  Because our choices are key objects, the only change we could make was adding more things to save.  

 

4. What We're Not Sure About 

While we have the key objects for now, it is certain that if we had a couple more weeks, what we save would heavily change. For example, what would we need to save to make sure the store knows the sales and orders of previous days? Customers and employees could be saved since loyalty, and workers are something shops remember. Choices like that. 