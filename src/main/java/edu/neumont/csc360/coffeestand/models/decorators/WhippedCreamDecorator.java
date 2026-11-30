package edu.neumont.csc360.coffeestand.models.decorators;

import edu.neumont.csc360.coffeestand.models.Beverage;
// Concrete Decorator - Extends Base Decorator and adds own contribution to wrapped Beverage
public class WhippedCreamDecorator extends BeverageDecorator {
    private static final double WHIPPED_CREAM_COST = 0.25;

    public WhippedCreamDecorator(Beverage wrappedBeverage) {
        super(wrappedBeverage);
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + "\n - Whipped Cream";
    }

    @Override
    public double getCost() {
        return wrappedBeverage.getCost() + WHIPPED_CREAM_COST;
    }
}
