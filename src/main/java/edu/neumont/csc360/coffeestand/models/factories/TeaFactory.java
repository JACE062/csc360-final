package edu.neumont.csc360.coffeestand.models.factories;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.Tea;

// Concrete Creator - Implements factory method
public class TeaFactory extends BeverageFactory {

    @Override
    protected Beverage createBeverage(Size size) {
        return new Tea(size);
    }
    
}
