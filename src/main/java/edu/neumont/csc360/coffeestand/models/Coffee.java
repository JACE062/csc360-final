package edu.neumont.csc360.coffeestand.models;

// Concrete Product - Implements product interface
public class Coffee implements Beverage {
    private final Size size;

    public Coffee(Size size) {
        this.size = size;
    }

    @Override
    public String getDescription() {
        return "Coffee - " + size;
    }

    @Override
    public double getCost() {
        return 5.99 + size.getUpcharge();
    }
    
}
