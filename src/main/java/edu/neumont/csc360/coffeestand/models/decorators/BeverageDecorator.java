package edu.neumont.csc360.coffeestand.models.decorators;

import edu.neumont.csc360.coffeestand.models.Beverage;
// Base Decorator - Abstract wrapper for all beverage add-on decorators, both is-a and has-a Beverage, to allow for stacking decorations
public abstract class BeverageDecorator implements Beverage {
    protected final Beverage wrappedBeverage;

    public BeverageDecorator(Beverage wrappedBeverage) {
        if (wrappedBeverage == null) {
            throw new IllegalArgumentException("wrappedBeverage cannot be null");
        }
        this.wrappedBeverage = wrappedBeverage;
    }    
}
