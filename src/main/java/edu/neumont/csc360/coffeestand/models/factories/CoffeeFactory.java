package edu.neumont.csc360.coffeestand.models.factories;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.Coffee;
import edu.neumont.csc360.coffeestand.models.Size;

// Concrete Creator - Implements factory method
public class CoffeeFactory extends BeverageFactory {

    @Override
    protected Beverage createBeverage(Size size) {
        return new Coffee(size);
    }
    
}
