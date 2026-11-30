package edu.neumont.csc360.coffeestand.models.decorators;

import edu.neumont.csc360.coffeestand.models.Beverage;
// Concrete Decorator - Extends Base Decorator and adds own contribution to wrapped Beverage
public class SyrupDecorator extends BeverageDecorator {
    private final SyrupType syrupType;
    private static final double SYRUP_COST = 0.50;
    
    public SyrupDecorator(Beverage wrappedBeverage, SyrupType syrupType) {
        super(wrappedBeverage);
        this.syrupType = syrupType != null ? syrupType : SyrupType.VANILLA;
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + "\n - " + syrupType + " Syrup";
    }

    @Override
    public double getCost() {
        return wrappedBeverage.getCost() + SYRUP_COST;
    }
}
