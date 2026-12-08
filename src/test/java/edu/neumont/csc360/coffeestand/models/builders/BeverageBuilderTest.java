package edu.neumont.csc360.coffeestand.models.builders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.RoastType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.TeaType;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupType;

class BeverageBuilderTest {
    private static final double DELTA = 0.001;

    @Test
    void customBuilderBuildsPlainBaseBeverages() {
        BeverageBuilder builder = new CustomBeverageBuilder();

        Beverage coffee = builder.setCoffee(Size.SMALL, RoastType.LIGHT).buildBeverage();
        assertEquals("LIGHT Roast Coffee - SMALL", coffee.getDescription());
        assertEquals(5.99, coffee.getCost(), DELTA);

        Beverage tea = builder.setTea(Size.MEDIUM, TeaType.GREEN).buildBeverage();
        assertEquals("GREEN Tea - MEDIUM", tea.getDescription());
        assertEquals(5.74, tea.getCost(), DELTA);

        Beverage steamer = builder.setSteamer(Size.LARGE, MilkType.ALMOND).buildBeverage();
        assertEquals("ALMOND Milk Steamer - LARGE", steamer.getDescription());
        assertEquals(6.29, steamer.getCost(), DELTA);
    }

    @Test
    void customBuilderSupportsFluentChainingWithAddOns() {
        BeverageBuilder builder = new CustomBeverageBuilder();

        Beverage drink = builder
            .setCoffee(Size.MEDIUM, RoastType.DARK) // 6.74
            .addMilk(MilkType.OAT)                  // +0.75
            .addSyrup(SyrupType.VANILLA)            // +0.50
            .addEspressoShot()                      // +0.75
            .addWhippedCream()                      // +0.25
            .buildBeverage();                       // 8.99

        assertEquals(8.99, drink.getCost(), DELTA);
        assertEquals(
            "DARK Roast Coffee - MEDIUM\n"
                + " - OAT Milk\n"
                + " - VANILLA Syrup\n"
                + " - XTRA Espresso Shot\n"
                + " - Whipped Cream",
            drink.getDescription()
        );
    }

    @Test
    void customBuilderThrowsWhenAddingOrBuildingWithoutBaseDrink() {
        BeverageBuilder builder = new CustomBeverageBuilder();

        assertThrows(IllegalStateException.class, () -> builder.addMilk(MilkType.WHOLE));
        assertThrows(IllegalStateException.class, () -> builder.addSyrup(SyrupType.VANILLA));
        assertThrows(IllegalStateException.class, builder::addEspressoShot);
        assertThrows(IllegalStateException.class, builder::addWhippedCream);
        assertThrows(IllegalStateException.class, builder::buildBeverage);
    }

    @Test
    void buildBeverageAndResetClearStateBetweenDrinks() {
        BeverageBuilder builder = new CustomBeverageBuilder();

        Beverage first = builder
            .setCoffee(Size.LARGE, RoastType.DARK)
            .addSyrup(SyrupType.HAZELNUT)
            .addWhippedCream()
            .buildBeverage();
        assertEquals(8.24, first.getCost(), DELTA);
        assertThrows(IllegalStateException.class, builder::buildBeverage);

        Beverage second = builder.setTea(Size.SMALL, TeaType.HERBAL).buildBeverage();
        assertEquals("HERBAL Tea - SMALL", second.getDescription());
        assertEquals(4.99, second.getCost(), DELTA);

        builder.setCoffee(Size.SMALL, RoastType.LIGHT).addEspressoShot();
        builder.reset();
        assertThrows(IllegalStateException.class, builder::buildBeverage);
    }

    @Test
    void baristaRejectsNullBuilder() {
        assertThrows(IllegalArgumentException.class, () -> new Barista(null));
    }

    @Test
    void baristaCreatesSignaturePumpkinSpiceLatte() {
        Barista barista = new Barista(new CustomBeverageBuilder());

        Beverage latte = barista.makePumpkinSpiceLatte(Size.MEDIUM, RoastType.DARK);
        assertEquals(8.24, latte.getCost(), DELTA);
        assertTrue(latte.getDescription().contains("DARK Roast Coffee - MEDIUM"));
        assertTrue(latte.getDescription().contains("WHOLE Milk"));
        assertTrue(latte.getDescription().contains("PUMPKIN_SPICE Syrup"));
        assertTrue(latte.getDescription().contains("XTRA Espresso Shot"));
        assertTrue(latte.getDescription().contains("Whipped Cream"));
    }

    @Test
    void baristaCreatesSignaturePeachSteamer() {
        Barista barista = new Barista(new CustomBeverageBuilder());

        Beverage steamer = barista.makePeachSteamer(Size.LARGE, MilkType.OAT);
        assertEquals(6.74, steamer.getCost(), DELTA);
        assertEquals("OAT Milk Steamer - LARGE\n - PEACH Syrup", steamer.getDescription());
    }

    @Test
    void baristaCreatesSignatureSpicedTea() {
        Barista barista = new Barista(new CustomBeverageBuilder());

        Beverage tea = barista.makeSpicedTea(Size.SMALL, TeaType.CHAI);
        assertEquals(5.49, tea.getCost(), DELTA);
        assertEquals("CHAI Tea - SMALL\n - CINNAMON Syrup", tea.getDescription());
    }

    @Test
    void baristaProducesIndependentDrinksAcrossConsecutiveCalls() {
        Barista barista = new Barista(new CustomBeverageBuilder());

        Beverage first = barista.makePumpkinSpiceLatte(Size.SMALL, RoastType.LIGHT);
        Beverage second = barista.makeSpicedTea(Size.SMALL, TeaType.GREEN);

        assertEquals(7.49, first.getCost(), DELTA);
        assertEquals(5.49, second.getCost(), DELTA);
        assertEquals("GREEN Tea - SMALL\n - CINNAMON Syrup", second.getDescription());
    }
}
