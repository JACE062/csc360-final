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

- **Design Patterns**: Integrate three design patterns (one Creational, one Structural, and one Behavioral).
- **Interactive Console**: Build out the step-by-step menu for ordering, customizing, and checking out.
- **Testing**: Write unit tests to ensure orders and totals calculate correctly.
- **Deployment**: Package the application into a deployable distribution (standalone executable or container).
