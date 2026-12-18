# Shoe Store OOP | Java Swing Coursework Project

A desktop shoe-selling demonstration created with **Java 17**, **Swing**, and an object-oriented layered structure. No external libraries, API keys, database, or dataset download required.

## Requirements and run instructions
- Install **JDK 17 or newer** (not only the JRE).
- **Windows:** extract ZIP, open the `ShoeStoreOOP` folder in IntelliJ IDEA, mark `src/main/java` as Sources Root if needed, and run `com.shoestore.Main`. Alternatively double-click `run.bat` with `java` and `javac` on PATH.
- **Linux/macOS:** run `./run.sh` from the project folder.
- The GUI requires a desktop display. For a headless demonstration, compile then run `com.shoestore.Demo`.

### Manual compilation (Windows PowerShell or terminal)
```sh
javac -d out src/main/java/com/shoestore/config/*.java src/main/java/com/shoestore/model/*.java src/main/java/com/shoestore/service/*.java src/main/java/com/shoestore/controller/*.java src/main/java/com/shoestore/view/*.java src/main/java/com/shoestore/*.java
java -cp out com.shoestore.Main
```
For Windows, IntelliJ's Run button or `run.bat` is recommended because shell wildcard handling differs.

## Using the application
1. Search for a brand, name, category or EU shoe size. Select a row in the catalog.
2. Set quantity and click **Add selected shoe to cart**. Stock limits are enforced.
3. To remove an item, select the corresponding catalog row and click **Remove selected catalog shoe from cart**.
4. Enter a customer name and select `CASH` or `CARD_SIMULATED`.
5. Click **Checkout and show receipt**. Stock decreases and the cart clears.
6. An automatic **10% discount** applies when the subtotal is **EUR 150 or more**.

## Architecture and classes
- `model`: `Shoe`, `Customer`, `CartItem`, `ShoppingCart`, `Store`, `Order`, `Payment`
- `service`: `ShoeService`, `CartService`, `DiscountService`, `InventoryService`, `PaymentService`, `ReceiptService`, `OrderService`
- `controller`: `ShopController`
- `view`: `MainWindow` (Swing GUI)
- `config`: `StoreSettings`
- root: `Main` (GUI entry), `Demo` (console demonstration)
- `tests/ShopTests.java`: dependency-free test runner

**OOP concepts:** encapsulation (private state and getters), composition (cart owns items, controller composes services), abstraction (UI calls controller methods), polymorphism through Swing listeners and overridden `toString`. The project deliberately favors composition over artificial inheritance.

## Testing
After compiling source code into `out`, run:
```sh
javac -cp out -d out tests/ShopTests.java
java -cp out ShopTests
java -cp out com.shoestore.Demo
```
The tests check quantity, totals, threshold discount, stock limits, stock decrement, cart reset, input validation, and search. Expected: **9 tests passed**. A captured console run is in `docs/demo-output.txt`.

## Design decisions and limitations
- Sample product records are **hand-authored fictional demonstration data**, not a research dataset. Brand labels are illustrative, not an affiliation.
- Prices are stored as `double` for teaching simplicity and rounded at the discount/total boundary; production money should use `BigDecimal`.
- Stock is **in-memory only** and resets when the program restarts. No real orders are stored by default.
- `CARD_SIMULATED` is **not** a real card transaction and must not be used to collect payment information.
- GUI shows receipts in a dialog; no print/export button is included. `OrderService.saveReceipt` offers a reusable text-export helper for future integration.
- This is a **single-user desktop prototype**, not a secure commercial storefront.

## Assessment hand-in checklist
- [x] Runnable Java application, source files, package structure, README, tests, sample output, project report PDF
- [ ] Run GUI on your own computer, capture genuine GUI screenshots, and add them to your report if required
- [ ] Record and explain your **own** video demonstration (suggested outline in `docs/VIDEO_SCRIPT.md`)
- [ ] Create your **own GitHub repository**, push the source and documentation, check links, and submit its URL
- [ ] Personalize the report with your own design decisions, lessons learned and any tutor-required information
- [ ] Do not modify the submitted Git repository after your assessment deadline

See `docs/Project_Report.pdf` for architecture, implementation, results, evaluation, and future work.
