# Coffee Stand Ordering System

A simple console application simulating a coffee stand ordering kiosk, built for **CSC360 - Design Principles** as my final project.

## Project Description

This project simulates a coffee stand where customers can select drinks, customize them with add-ons (such as milk options and syrups), review their order, and check out. With this as the simple framework, the underlying code will be focused on employing the design patterns we are learning.

## Project Structure

The project is built with **Maven** and organized using an **MVC (Model-View-Controller)** layout:

```text
csc360-final/
├── pom.xml                                      # Maven project configuration and dependencies
├── src/
│   ├── main/
│   │   └── java/edu/neumont/csc360/coffeestand/
│   │       ├── Main.java                        # Application entrypoint
│   │       ├── controllers/                     # Application flow and user interaction logic
│   │       ├── models/                          # Drink data, order details, and pricing logic
│   │       │   ├── builders/                    # BeverageBuilder, CustomBeverageBuilder, and Barista director
│   │       │   ├── decorators/                  # BeverageDecorator and concrete add-on decorators
│   │       │   └── payments/                    # PaymentStrategy, concrete payment methods, and Checkout context
│   │       └── views/                           # Console menus, prompts, and receipt displays
│   └── test/
│       └── java/edu/neumont/csc360/coffeestand/ # Unit test suites
├── .gitignore
└── README.md
```

- **Models**: Store drink items, ingredients, order state, and calculate totals.
- **Views**: Handle console output, display menus, and collect user input.
- **Controllers**: Connect the views and models to run the ordering loop.
- **Main**: Application entrypoint.
- **Tests**: Verify that orders and pricing calculations work as expected.

## Design Patterns

### Creational — Builder
- **How it works:** `BeverageBuilder` (Builder interface) defines fluent, step-by-step methods for starting a base drink (`Coffee`, `Tea`, or `Steamer`) and layering add-ons. `CustomBeverageBuilder` (Concrete Builder) implements those steps by instantiating the base `Beverage` and wrapping it with decorators before returning the finished product and resetting state. `Barista` (Director) uses `BeverageBuilder` to assemble preset menu recipes (such as Pumpkin Spice Latte, Peach Steamer, and Spiced Tea), while callers can also drive the builder directly for custom orders.
- **Why it helps:** Eliminates deeply nested decorator constructors, enforces valid build order (`ensureBeverageInitialized()`), and cleanly separates step-by-step drink construction from both preset recipes and custom ordering logic.

### Structural — Decorator
- **How it works:** `BeverageDecorator` (abstract Base Decorator) both implements and wraps `Beverage` (guarding against `null`), allowing concrete decorators (`MilkDecorator`, `SyrupDecorator`, `WhippedCreamDecorator`, and `EspressoShotDecorator`) to dynamically layer add-ons onto any base drink or already-decorated drink. Each decorator delegates to the wrapped `Beverage` and appends its own receipt line and cost.
- **Why it helps:** Avoids a subclass explosion for every drink-and-add-on combination. Any add-on can be combined with any `Beverage` at runtime, in any order or stacked multiple times (such as extra espresso shots), without modifying existing drink classes.

### Behavioral — Strategy
- **How it works:** `PaymentStrategy` (Strategy interface) defines the `pay(double)` and `getMethodName()` contract implemented by `CashPayment`, `CardPayment`, and `LoyaltyPointsPayment` (Concrete Strategies), each encapsulating its own payment validation and calculation logic and returning a `PaymentResult`. `Checkout` (Context) holds a `PaymentStrategy` that can be swapped at runtime via `setPaymentStrategy(PaymentStrategy)` and applies it to a `Beverage` through `payForBeverage(Beverage)`.
- **Why it helps:** Keeps checkout logic decoupled from individual payment algorithms (no conditional branching per payment method), makes switching payment methods at runtime effortless (e.g., retrying with another method after a decline), and lets new payment options be added without modifying `Checkout`.

## Building and Running

### Prerequisites
- JDK 21 or newer
- Apache Maven (or an IDE with Maven support)

### Build Executable JAR
```bash
mvn clean package
```

### Run Application
```bash
java -jar target/coffeestand-1.0.0-SNAPSHOT.jar
```
*(Or run `Main.java` directly from your IDE.)*

## Future Plans

- **Interactive Console**: Build out the step-by-step menu for ordering, customizing, and checking out.
- **Testing**: Write unit tests to ensure orders and totals calculate correctly.
- **Deployment**: Package the application into a deployable distribution (standalone executable or container).
