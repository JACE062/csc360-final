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
│   │       │   ├── decorators/                  # BeverageDecorator and concrete add-on decorators
│   │       │   └── factories/                   # BeverageFactory and concrete drink factories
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

### Creational — Factory Method
- **How it works:** `BeverageFactory` (abstract Creator) handles shared ordering steps like validating the requested `Size` (defaulting `null` to `MEDIUM`), then delegates drink instantiation to its subclasses (`CoffeeFactory`, `TeaFactory`, and `SteamerFactory`) through `createBeverage(Size)`. Each concrete factory returns a `Coffee`, `Tea`, or `Steamer` behind the `Beverage` interface.
- **Why it helps:** Decouples object creation from the rest of the application so callers only depend on `Beverage` and `BeverageFactory`. Adding a new drink later only requires creating a new `Beverage` and `BeverageFactory` subclass without changing existing ordering or validation code.

### Structural — Decorator
- **How it works:** `BeverageDecorator` (abstract Base Decorator) both implements and wraps `Beverage` (guarding against `null`), allowing concrete decorators (`MilkDecorator`, `SyrupDecorator`, `WhippedCreamDecorator`, and `EspressoShotDecorator`) to dynamically layer add-ons onto any base drink or already-decorated drink. Each decorator delegates to the wrapped `Beverage` and appends its own receipt line and cost.
- **Why it helps:** Avoids a subclass explosion for every drink-and-add-on combination. Any add-on can be combined with any `Beverage` at runtime, in any order or stacked multiple times (such as extra espresso shots), without modifying existing drink classes.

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

- **Design Patterns**: Integrate the remaining Behavioral pattern alongside Factory Method and Decorator.
- **Interactive Console**: Build out the step-by-step menu for ordering, customizing, and checking out.
- **Testing**: Write unit tests to ensure orders and totals calculate correctly.
- **Deployment**: Package the application into a deployable distribution (standalone executable or container).
