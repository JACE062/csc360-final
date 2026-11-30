package edu.neumont.csc360.coffeestand.models;

// Concrete Product - Implements product interface
public class Tea implements Beverage {
    private final Size size;

    public Tea(Size size) {
        this.size = size;
    }

    @Override
    public String getDescription() {
        return "Tea - " + size;
    }

    @Override
    public double getCost() {
        return 4.99 + size.getUpcharge();
    }
}
