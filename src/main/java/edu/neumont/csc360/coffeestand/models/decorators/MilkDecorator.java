package edu.neumont.csc360.coffeestand.models.decorators;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.MilkType;
// Concrete Decorator - Extends Base Decorator and adds own contribution to wrapped Beverage
public class MilkDecorator extends BeverageDecorator {
    private final MilkType milkType;

    public MilkDecorator(Beverage wrappedBeverage, MilkType milkType) {
        super(wrappedBeverage);
        this.milkType = (milkType != null) ? milkType : MilkType.WHOLE;
    }

    @Override
    public String getDescription() {
        return wrappedBeverage.getDescription() + "\n - " + milkType + " Milk";
    }

    @Override
    public double getCost() {
        return wrappedBeverage.getCost() + milkType.getCost();
    }
}
