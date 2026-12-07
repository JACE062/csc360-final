package edu.neumont.csc360.coffeestand.models.builders;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.RoastType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.TeaType;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupType;

// Builder - Interface to specify methods for creating object parts (Builder Pattern)
public interface BeverageBuilder {

    BeverageBuilder setCoffee(Size size, RoastType roastType);
    BeverageBuilder setTea(Size size, TeaType teaType);
    BeverageBuilder setSteamer(Size size, MilkType milkType);
    
    BeverageBuilder addMilk(MilkType milkType);
    BeverageBuilder addSyrup(SyrupType syrupType);
    BeverageBuilder addEspressoShot();
    BeverageBuilder addWhippedCream();

    void reset();
    Beverage buildBeverage();
}
