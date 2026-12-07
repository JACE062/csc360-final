package edu.neumont.csc360.coffeestand.models.builders;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.Coffee;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.RoastType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.Steamer;
import edu.neumont.csc360.coffeestand.models.Tea;
import edu.neumont.csc360.coffeestand.models.TeaType;
import edu.neumont.csc360.coffeestand.models.decorators.EspressoShotDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.MilkDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupType;
import edu.neumont.csc360.coffeestand.models.decorators.WhippedCreamDecorator;

// Concrete Builder - Implemented Builder with object creation functionality (Builder Pattern)
public class CustomBeverageBuilder implements BeverageBuilder {
    private Beverage beverage;

    private void ensureBeverageInitialized() {
        if (beverage == null) {
            throw new IllegalStateException("Cannot add to or build a null beverage");
        }
    }

    @Override
    public BeverageBuilder setCoffee(Size size, RoastType roastType) {
        beverage = new Coffee(size, roastType);
        return this;
    }

    @Override
    public BeverageBuilder setTea(Size size, TeaType teaType) {
        beverage = new Tea(size, teaType);
        return this;
    }

    @Override
    public BeverageBuilder setSteamer(Size size, MilkType milkType) {
        beverage = new Steamer(size, milkType);
        return this;
    }

    @Override
    public BeverageBuilder addMilk(MilkType milkType) {
        ensureBeverageInitialized();
        beverage = new MilkDecorator(beverage, milkType);
        return this;
    }

    @Override
    public BeverageBuilder addSyrup(SyrupType syrupType) {
        ensureBeverageInitialized();
        beverage = new SyrupDecorator(beverage, syrupType);
        return this;
    }

    @Override
    public BeverageBuilder addEspressoShot() {
        ensureBeverageInitialized();
        beverage = new EspressoShotDecorator(beverage);
        return this;
    }

    @Override
    public BeverageBuilder addWhippedCream() {
        ensureBeverageInitialized();
        beverage = new WhippedCreamDecorator(beverage);
        return this;
    }

    @Override
    public void reset() {
        this.beverage = null;
    }

    @Override
    public Beverage buildBeverage() {
        ensureBeverageInitialized();
        Beverage builtBeverage = beverage;
        reset();
        return builtBeverage;
    }
    
}
