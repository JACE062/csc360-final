package edu.neumont.csc360.coffeestand;

import java.util.Scanner;

import edu.neumont.csc360.coffeestand.controllers.CoffeeStandController;
import edu.neumont.csc360.coffeestand.models.builders.Barista;
import edu.neumont.csc360.coffeestand.models.builders.BeverageBuilder;
import edu.neumont.csc360.coffeestand.models.builders.CustomBeverageBuilder;
import edu.neumont.csc360.coffeestand.models.payments.Checkout;
import edu.neumont.csc360.coffeestand.views.ConsoleView;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleView view = new ConsoleView(scanner);
            BeverageBuilder builder = new CustomBeverageBuilder();
            Barista barista = new Barista(builder);
            Checkout checkout = new Checkout();

            CoffeeStandController controller = new CoffeeStandController(view, builder, barista, checkout);
            controller.run();
        }
    }
}
