package edu.neumont.csc360.coffeestand.models.decorators;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.Coffee;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.RoastType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.Tea;
import edu.neumont.csc360.coffeestand.models.TeaType;

class BeverageDecoratorTest {
    private static final double DELTA = 0.001;

    @Test
    void decoratorsRejectNullWrappedBeverage() {
        assertThrows(IllegalArgumentException.class, () -> new MilkDecorator(null, MilkType.OAT));
        assertThrows(IllegalArgumentException.class, () -> new SyrupDecorator(null, SyrupType.VANILLA));
        assertThrows(IllegalArgumentException.class, () -> new WhippedCreamDecorator(null));
        assertThrows(IllegalArgumentException.class, () -> new EspressoShotDecorator(null));
    }

    @Test
    void milkDecoratorAddsUpchargeAndDescriptionForEachMilkType() {
        Beverage base = new Coffee(Size.SMALL, RoastType.MEDIUM);

        Beverage whole = new MilkDecorator(base, MilkType.WHOLE);
        assertEquals(5.99, whole.getCost(), DELTA);
        assertEquals("MEDIUM Roast Coffee - SMALL\n - WHOLE Milk", whole.getDescription());

        Beverage oat = new MilkDecorator(base, MilkType.OAT);
        assertEquals(6.74, oat.getCost(), DELTA);
        assertEquals("MEDIUM Roast Coffee - SMALL\n - OAT Milk", oat.getDescription());

        Beverage almond = new MilkDecorator(base, MilkType.ALMOND);
        assertEquals(6.79, almond.getCost(), DELTA);
        assertEquals("MEDIUM Roast Coffee - SMALL\n - ALMOND Milk", almond.getDescription());

        Beverage soy = new MilkDecorator(base, MilkType.SOY);
        assertEquals(6.84, soy.getCost(), DELTA);
        assertEquals("MEDIUM Roast Coffee - SMALL\n - SOY Milk", soy.getDescription());
    }

    @Test
    void milkDecoratorDefaultsNullMilkTypeToWhole() {
        Beverage decorated = new MilkDecorator(new Coffee(Size.SMALL, RoastType.LIGHT), null);
        assertEquals(5.99, decorated.getCost(), DELTA);
        assertEquals("LIGHT Roast Coffee - SMALL\n - WHOLE Milk", decorated.getDescription());
    }

    @Test
    void syrupDecoratorAddsFlatCostAndFlavorDescription() {
        Beverage base = new Tea(Size.SMALL, TeaType.GREEN);
        Beverage decorated = new SyrupDecorator(base, SyrupType.PEACH);
        assertEquals(5.49, decorated.getCost(), DELTA);
        assertEquals("GREEN Tea - SMALL\n - PEACH Syrup", decorated.getDescription());
    }

    @Test
    void syrupDecoratorDefaultsNullSyrupTypeToVanilla() {
        Beverage decorated = new SyrupDecorator(new Tea(Size.SMALL, TeaType.BLACK), null);
        assertEquals(5.49, decorated.getCost(), DELTA);
        assertEquals("BLACK Tea - SMALL\n - VANILLA Syrup", decorated.getDescription());
    }

    @Test
    void whippedCreamDecoratorAddsCostAndDescription() {
        Beverage decorated = new WhippedCreamDecorator(new Coffee(Size.SMALL, RoastType.DARK));
        assertEquals(6.24, decorated.getCost(), DELTA);
        assertEquals("DARK Roast Coffee - SMALL\n - Whipped Cream", decorated.getDescription());
    }

    @Test
    void espressoShotDecoratorAddsCostAndDescription() {
        Beverage decorated = new EspressoShotDecorator(new Coffee(Size.SMALL, RoastType.DARK));
        assertEquals(6.74, decorated.getCost(), DELTA);
        assertEquals("DARK Roast Coffee - SMALL\n - XTRA Espresso Shot", decorated.getDescription());
    }

    @Test
    void stackingMultipleAndDuplicateDecoratorsAccumulatesCostAndPreservesOrder() {
        Beverage drink = new Coffee(Size.LARGE, RoastType.DARK); // 7.49
        drink = new MilkDecorator(drink, MilkType.OAT);          // +0.75 = 8.24
        drink = new SyrupDecorator(drink, SyrupType.VANILLA);    // +0.50 = 8.74
        drink = new SyrupDecorator(drink, SyrupType.HAZELNUT);   // +0.50 = 9.24
        drink = new EspressoShotDecorator(drink);                // +0.75 = 9.99
        drink = new EspressoShotDecorator(drink);                // +0.75 = 10.74
        drink = new WhippedCreamDecorator(drink);                // +0.25 = 10.99

        assertEquals(10.99, drink.getCost(), DELTA);
        assertEquals(
            "DARK Roast Coffee - LARGE\n"
                + " - OAT Milk\n"
                + " - VANILLA Syrup\n"
                + " - HAZELNUT Syrup\n"
                + " - XTRA Espresso Shot\n"
                + " - XTRA Espresso Shot\n"
                + " - Whipped Cream",
            drink.getDescription()
        );
    }
}
