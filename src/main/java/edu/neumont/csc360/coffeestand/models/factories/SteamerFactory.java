package edu.neumont.csc360.coffeestand.models.factories;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.Steamer;

// Concrete Creator - Implements factory method
public class SteamerFactory extends BeverageFactory {

    @Override
    protected Beverage createBeverage(Size size) {
        return new Steamer(size);
    }
    
}
