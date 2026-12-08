package edu.neumont.csc360.coffeestand.views;

import java.util.Scanner;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.payments.PaymentResult;

// View - Handles all console input and formatted output
public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView() {
        this(new Scanner(System.in));
    }

    public ConsoleView(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("scanner cannot be null");
        }
        this.scanner = scanner;
    }

    public void displayWelcome() {
        System.out.println("=========================================");
        System.out.println("  Coffee Stand Ordering System (CSC360)  ");
        System.out.println("=========================================");
    }

    public void displayStepHeader(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    public void displayBeverageSummary(Beverage beverage) {
        if (beverage == null) {
            throw new IllegalArgumentException("beverage cannot be null");
        }
        System.out.println();
        System.out.println("Current Drink:");
        System.out.println(beverage.getDescription());
        System.out.printf("Total: $%.2f%n", beverage.getCost());
    }

    public void displayPaymentResult(PaymentResult result) {
        if (result == null) {
            throw new IllegalArgumentException("result cannot be null");
        }
        String prefix = result.success() ? "[APPROVED] " : "[DECLINED] ";
        System.out.println(prefix + result.message());
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayGoodbye() {
        System.out.println();
        System.out.println("Thank you for visiting the Coffee Stand!");
    }

    public int promptMenuChoice(String header, String[] options) {
        if (options == null || options.length == 0) {
            throw new IllegalArgumentException("options cannot be null or empty");
        }
        System.out.println();
        System.out.println(header);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        while (true) {
            System.out.print("Choose an option (1-" + options.length + "): ");
            String line = readLineOrThrow();
            try {
                int choice = Integer.parseInt(line.trim());
                if (choice >= 1 && choice <= options.length) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {
                // Re-prompt on non-numeric input
            }
            System.out.println("Invalid selection. Please enter a number between 1 and " + options.length + ".");
        }
    }

    public Size promptSize() {
        Size[] sizes = Size.values();
        String[] options = new String[sizes.length];
        for (int i = 0; i < sizes.length; i++) {
            options[i] = String.format("%s (+$%.2f)", sizes[i].name(), sizes[i].getUpcharge());
        }
        int choice = promptMenuChoice("Select Size:", options);
        return sizes[choice - 1];
    }

    public MilkType promptMilkType() {
        MilkType[] milks = MilkType.values();
        String[] options = new String[milks.length];
        for (int i = 0; i < milks.length; i++) {
            options[i] = String.format("%s Milk (+$%.2f)", milks[i].name(), milks[i].getCost());
        }
        int choice = promptMenuChoice("Select Milk Type:", options);
        return milks[choice - 1];
    }

    public <E extends Enum<E>> E promptEnumChoice(String header, E[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("values cannot be null or empty");
        }
        String[] options = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            options[i] = values[i].name().replace('_', ' ');
        }
        int choice = promptMenuChoice(header, options);
        return values[choice - 1];
    }

    public double promptDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = readLineOrThrow();
            try {
                double value = Double.parseDouble(line.trim());
                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Re-prompt on invalid decimal input
            }
            System.out.println("Invalid amount. Please enter a non-negative number.");
        }
    }

    public String promptString(String prompt) {
        System.out.print(prompt);
        return readLineOrThrow().trim();
    }

    private String readLineOrThrow() {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("No more input available");
        }
        return scanner.nextLine();
    }
}
