package edu.neumont.csc360.coffeestand.models;

// Product - Defines object type (Factory Method Pattern)
// Component Interface - Defines contract for base & decorated objects (Decorator Pattern)
public interface Beverage {
    String getDescription();

    double getCost();
}
