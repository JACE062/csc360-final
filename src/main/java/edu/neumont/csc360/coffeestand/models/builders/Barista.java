package edu.neumont.csc360.coffeestand.models.builders;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.RoastType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.TeaType;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupType;

// Director - Defines pre-set steps for constructing an object using the builder (Builder Pattern)
public class Barista {
    private final BeverageBuilder builder;

    public Barista(BeverageBuilder builder) {
        if (builder == null) {
            throw new IllegalArgumentException("builder cannot be null");
        }
        this.builder = builder;
    }

    public Beverage makePumpkinSpiceLatte(Size size, RoastType roastType) {
        builder.setCoffee(size, roastType);
        builder.addMilk(MilkType.WHOLE);
        builder.addSyrup(SyrupType.PUMPKIN_SPICE);
        builder.addEspressoShot();
        builder.addWhippedCream();

        return builder.buildBeverage();
    }

    public Beverage makePeachSteamer(Size size, MilkType milkType) {
        builder.setSteamer(size, milkType).addSyrup(SyrupType.PEACH);

        return builder.buildBeverage();
    }

    public Beverage makeSpicedTea(Size size, TeaType teaType) {
        return builder.setTea(size, teaType).addSyrup(SyrupType.CINNAMON).buildBeverage();
    }
}
