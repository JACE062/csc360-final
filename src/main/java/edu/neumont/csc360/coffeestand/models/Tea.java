package edu.neumont.csc360.coffeestand.models;

// Concrete Product - Concrete Object that can be built (Builder Pattern)
// Concrete Component - Implements core, undecorated behavior for decorators to wrap (Decorator Pattern)
public class Tea implements Beverage {
    private final Size size;
    private final TeaType teaType;

    public Tea(Size size, TeaType teaType) {
        this.size = size != null ? size : Size.MEDIUM;
        this.teaType = (teaType != null) ? teaType : TeaType.BLACK;
    }

    @Override
    public String getDescription() {
        return teaType + " Tea - " + size;
    }

    @Override
    public double getCost() {
        return 4.99 + size.getUpcharge();
    }
}
