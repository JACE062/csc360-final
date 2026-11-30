package edu.neumont.csc360.coffeestand.models;

// Concrete Product - Implements product interface (Factory Method Pattern)
// Concrete Component - Implements core, undecorated behavior for decorators to wrap (Decorator Pattern)
public class Steamer implements Beverage {
    private final Size size;

    public Steamer(Size size) {
        this.size = size;
    }

    @Override
    public String getDescription() {
        return "Steamer - " + size;
    }

    @Override
    public double getCost() {
        return 3.99 + size.getUpcharge();
    }
}
