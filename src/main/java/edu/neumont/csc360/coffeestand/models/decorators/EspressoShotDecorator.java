package edu.neumont.csc360.coffeestand.models.decorators;

import edu.neumont.csc360.coffeestand.models.Beverage;
// Concrete Decorator - Extends Base Decorator and adds own contribution to wrapped Beverage
public class EspressoShotDecorator extends BeverageDecorator {
    private static final double SHOT_COST = 0.75;

    public EspressoShotDecorator(Beverage wrappedBeverage) {
        super(wrappedBeverage);
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + "\n - XTRA Espresso Shot";
    }

    @Override
    public double getCost() {
        return wrappedBeverage.getCost() + SHOT_COST;
    }
}
