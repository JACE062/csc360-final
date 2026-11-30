package edu.neumont.csc360.coffeestand.models.factories;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.Size;

// Creator - Defines factory method
public abstract class BeverageFactory {
    public Beverage orderBeverage(Size size) {
        Size validatedSize = size != null ? size : Size.MEDIUM;
        return createBeverage(validatedSize);
    }

    protected abstract Beverage createBeverage(Size size);
}
