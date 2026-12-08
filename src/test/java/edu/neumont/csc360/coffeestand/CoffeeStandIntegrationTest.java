package edu.neumont.csc360.coffeestand;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.neumont.csc360.coffeestand.controllers.CoffeeStandController;
import edu.neumont.csc360.coffeestand.models.builders.Barista;
import edu.neumont.csc360.coffeestand.models.builders.BeverageBuilder;
import edu.neumont.csc360.coffeestand.models.builders.CustomBeverageBuilder;
import edu.neumont.csc360.coffeestand.models.payments.Checkout;
import edu.neumont.csc360.coffeestand.views.ConsoleView;

class CoffeeStandIntegrationTest {

    @Test
    void controllerRejectsNullDependencies() {
        ConsoleView view = new ConsoleView(new Scanner(new StringReader("")));
        BeverageBuilder builder = new CustomBeverageBuilder();
        Barista barista = new Barista(builder);
        Checkout checkout = new Checkout();

        assertThrows(IllegalArgumentException.class, () -> new CoffeeStandController(null, builder, barista, checkout));
        assertThrows(IllegalArgumentException.class, () -> new CoffeeStandController(view, null, barista, checkout));
        assertThrows(IllegalArgumentException.class, () -> new CoffeeStandController(view, builder, null, checkout));
        assertThrows(IllegalArgumentException.class, () -> new CoffeeStandController(view, builder, barista, null));
    }

    @Test
    void fullConsoleSessionExercisesBuilderDecoratorAndStrategySequentially() {
        String simulatedInput = String.join(
            System.lineSeparator(),
            "abc",                 // Invalid menu input (re-prompt)
            "99",                  // Out-of-range menu input (re-prompt)
            "1",                   // Order Signature Drink
            "1",                   // Pumpkin Spice Latte
            "2",                   // MEDIUM
            "3",                   // DARK roast
            "4",                   // Add Extra Espresso Shot ($8.24 -> $8.99)
            "5",                   // Done customizing
            "3",                   // Loyalty Points Payment (1000 -> 101 pts, approved)
            "2",                   // Build Custom Drink
            "1",                   // Coffee
            "3",                   // LARGE
            "1",                   // LIGHT roast ($7.49)
            "1",                   // Add Milk
            "2",                   // OAT ($8.24)
            "2",                   // Add Syrup
            "1",                   // VANILLA ($8.74)
            "3",                   // Add Whipped Cream ($8.99)
            "5",                   // Done customizing
            "3",                   // Loyalty Points Payment (insufficient -> declined)
            "2",                   // Card Payment
            "1234",                // Invalid card number -> declined
            "2",                   // Card Payment
            "1234-5678-1234-5678", // Valid card number -> approved
            "3"                    // Exit
        ) + System.lineSeparator();

        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(new StringReader(simulatedInput));
             PrintStream testOut = new PrintStream(captured, true, StandardCharsets.UTF_8)) {
            System.setOut(testOut);

            ConsoleView view = new ConsoleView(scanner);
            BeverageBuilder builder = new CustomBeverageBuilder();
            Barista barista = new Barista(builder);
            Checkout checkout = new Checkout();

            new CoffeeStandController(view, builder, barista, checkout).run();
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Invalid selection."));
        assertTrue(output.contains("Step 1: Build Your Drink"));
        assertTrue(output.contains("Step 2: Customize Your Drink"));
        assertTrue(output.contains("Step 3: Checkout & Payment"));
        assertTrue(output.contains("DARK Roast Coffee - MEDIUM"));
        assertTrue(output.contains("[APPROVED] Loyalty Points Payment Completed - Remaining Points: 101"));
        assertTrue(output.contains("LIGHT Roast Coffee - LARGE"));
        assertTrue(output.contains("[DECLINED] Not enough loyalty points to cover transaction"));
        assertTrue(output.contains("[DECLINED] Invalid card number: must be 16 digits"));
        assertTrue(output.contains("[APPROVED] Card Payment Completed (****-****-****-5678) - Charged: $8.99"));
        assertTrue(output.contains("Thank you for visiting the Coffee Stand!"));
    }
}
