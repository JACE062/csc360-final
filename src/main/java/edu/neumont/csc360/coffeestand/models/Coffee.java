package edu.neumont.csc360.coffeestand.models;

// Concrete Product - Concrete Object that can be built (Builder Pattern)
// Concrete Component - Implements core, undecorated behavior for decorators to wrap (Decorator Pattern)
public class Coffee implements Beverage {
    private final Size size;
    private final RoastType roastType;

    public Coffee(Size size, RoastType roastType) {
        this.size = size != null ? size : Size.MEDIUM;
        this.roastType = (roastType != null) ? roastType : RoastType.MEDIUM;
    }

    @Override
    public String getDescription() {
        return roastType + " Roast Coffee - " + size;
    }

    @Override
    public double getCost() {
        return 5.99 + size.getUpcharge();
    }
}
