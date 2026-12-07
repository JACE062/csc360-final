package edu.neumont.csc360.coffeestand.models;

// Product - Defines object type to be built (Builder Pattern)
// Component Interface - Defines contract for base & decorated objects (Decorator Pattern)
public interface Beverage {
    String getDescription();

    double getCost();
}
