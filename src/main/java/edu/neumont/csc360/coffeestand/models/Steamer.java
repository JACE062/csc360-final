package edu.neumont.csc360.coffeestand.models;

// Concrete Product - Concrete Object that can be built (Builder Pattern)
// Concrete Component - Implements core, undecorated behavior for decorators to wrap (Decorator Pattern)
public class Steamer implements Beverage {
    private final Size size;
    private final MilkType milkType;

    public Steamer(Size size, MilkType milkType) {
        this.size = size != null ? size : Size.MEDIUM;
        this.milkType = (milkType != null) ? milkType : MilkType.WHOLE;
    }

    @Override
    public String getDescription() {
        return milkType + " Milk Steamer - " + size;
    }

    @Override
    public double getCost() {
        return 3.99 + size.getUpcharge() + milkType.getCost();
    }
}
