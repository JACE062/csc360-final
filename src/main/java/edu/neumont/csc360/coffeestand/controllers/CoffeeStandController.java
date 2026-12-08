package edu.neumont.csc360.coffeestand.controllers;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.RoastType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.TeaType;
import edu.neumont.csc360.coffeestand.models.builders.Barista;
import edu.neumont.csc360.coffeestand.models.builders.BeverageBuilder;
import edu.neumont.csc360.coffeestand.models.decorators.EspressoShotDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.MilkDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupType;
import edu.neumont.csc360.coffeestand.models.decorators.WhippedCreamDecorator;
import edu.neumont.csc360.coffeestand.models.payments.CardPayment;
import edu.neumont.csc360.coffeestand.models.payments.CashPayment;
import edu.neumont.csc360.coffeestand.models.payments.Checkout;
import edu.neumont.csc360.coffeestand.models.payments.LoyaltyPointsPayment;
import edu.neumont.csc360.coffeestand.models.payments.PaymentResult;
import edu.neumont.csc360.coffeestand.views.ConsoleView;

// Controller - Orchestrates the Builder, Decorator, and Strategy workflow
public class CoffeeStandController {
    private final ConsoleView view;
    private final BeverageBuilder builder;
    private final Barista barista;
    private final Checkout checkout;
    private final LoyaltyPointsPayment loyaltyAccount;

    public CoffeeStandController(ConsoleView view, BeverageBuilder builder, Barista barista, Checkout checkout) {
        if (view == null) {
            throw new IllegalArgumentException("view cannot be null");
        }
        if (builder == null) {
            throw new IllegalArgumentException("builder cannot be null");
        }
        if (barista == null) {
            throw new IllegalArgumentException("barista cannot be null");
        }
        if (checkout == null) {
            throw new IllegalArgumentException("checkout cannot be null");
        }
        this.view = view;
        this.builder = builder;
        this.barista = barista;
        this.checkout = checkout;
        this.loyaltyAccount = new LoyaltyPointsPayment(1000);
    }

    public void run() {
        view.displayWelcome();
        while (true) {
            Beverage beverage = buildBeverage();
            if (beverage == null) {
                view.displayGoodbye();
                return;
            }
            beverage = customizeBeverage(beverage);
            processCheckout(beverage);
        }
    }

    private Beverage buildBeverage() {
        view.displayStepHeader("Step 1: Build Your Drink");
        int choice = view.promptMenuChoice("How would you like to start your drink?", new String[] {
            "Order Signature Drink",
            "Build Custom Drink",
            "Exit"
        });

        return switch (choice) {
            case 1 -> orderSignatureDrink();
            case 2 -> buildCustomDrink();
            default -> null;
        };
    }

    private Beverage orderSignatureDrink() {
        int choice = view.promptMenuChoice("Select Signature Drink:", new String[] {
            "Pumpkin Spice Latte",
            "Peach Steamer",
            "Spiced Tea"
        });
        Size size = view.promptSize();

        return switch (choice) {
            case 1 -> barista.makePumpkinSpiceLatte(
                size,
                view.promptEnumChoice("Select Roast Type:", RoastType.values())
            );
            case 2 -> barista.makePeachSteamer(size, view.promptMilkType());
            case 3 -> barista.makeSpicedTea(
                size,
                view.promptEnumChoice("Select Tea Type:", TeaType.values())
            );
            default -> throw new IllegalStateException("Unexpected drink choice: " + choice);
        };
    }

    private Beverage buildCustomDrink() {
        int choice = view.promptMenuChoice("Select Base Drink:", new String[] {
            "Coffee ($5.99)",
            "Tea ($4.99)",
            "Steamer ($3.99)"
        });
        Size size = view.promptSize();

        switch (choice) {
            case 1 -> builder.setCoffee(size, view.promptEnumChoice("Select Roast Type:", RoastType.values()));
            case 2 -> builder.setTea(size, view.promptEnumChoice("Select Tea Type:", TeaType.values()));
            case 3 -> builder.setSteamer(size, view.promptMilkType());
            default -> throw new IllegalStateException("Unexpected base drink choice: " + choice);
        }
        return builder.buildBeverage();
    }

    private Beverage customizeBeverage(Beverage beverage) {
        view.displayStepHeader("Step 2: Customize Your Drink");
        while (true) {
            view.displayBeverageSummary(beverage);
            int choice = view.promptMenuChoice("Customize Drink (Add-ons):", new String[] {
                "Add Milk",
                "Add Syrup",
                "Add Whipped Cream (+$0.25)",
                "Add Extra Espresso Shot (+$0.75)",
                "Done Customizing -> Proceed to Checkout"
            });

            switch (choice) {
                case 1 -> beverage = new MilkDecorator(beverage, view.promptMilkType());
                case 2 -> beverage = new SyrupDecorator(
                    beverage,
                    view.promptEnumChoice("Select Syrup Flavor:", SyrupType.values())
                );
                case 3 -> beverage = new WhippedCreamDecorator(beverage);
                case 4 -> beverage = new EspressoShotDecorator(beverage);
                case 5 -> {
                    return beverage;
                }
                default -> throw new IllegalStateException("Unexpected add-on choice: " + choice);
            }
        }
    }

    private void processCheckout(Beverage beverage) {
        view.displayStepHeader("Step 3: Checkout & Payment");
        view.displayBeverageSummary(beverage);

        while (true) {
            int choice = view.promptMenuChoice("Select Payment Method:", new String[] {
                "Cash Payment",
                "Card Payment",
                "Loyalty Points Payment",
                "Cancel Order"
            });

            switch (choice) {
                case 1 -> {
                    double cash = view.promptDouble("Enter cash tendered: $");
                    checkout.setPaymentStrategy(new CashPayment(cash));
                }
                case 2 -> {
                    String card = view.promptString("Enter 16-digit card number: ");
                    checkout.setPaymentStrategy(new CardPayment(card));
                }
                case 3 -> checkout.setPaymentStrategy(loyaltyAccount);
                case 4 -> {
                    view.displayMessage("Order canceled.");
                    return;
                }
                default -> throw new IllegalStateException("Unexpected payment choice: " + choice);
            }

            PaymentResult result = checkout.payForBeverage(beverage);
            view.displayPaymentResult(result);
            if (result.success()) {
                return;
            }
            view.displayMessage("Please try again or choose another payment method.");
        }
    }
}
