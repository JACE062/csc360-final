package edu.neumont.csc360.coffeestand.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BeverageTest {
    private static final double DELTA = 0.001;

    @Test
    void coffeeCalculatesCostsForAllSizes() {
        assertEquals(5.99, new Coffee(Size.SMALL, RoastType.LIGHT).getCost(), DELTA);
        assertEquals(6.74, new Coffee(Size.MEDIUM, RoastType.MEDIUM).getCost(), DELTA);
        assertEquals(7.49, new Coffee(Size.LARGE, RoastType.DARK).getCost(), DELTA);
    }

    @Test
    void coffeeFormatsDescriptionWithRoastAndSize() {
        Beverage coffee = new Coffee(Size.LARGE, RoastType.DARK);
        assertEquals("DARK Roast Coffee - LARGE", coffee.getDescription());
    }

    @Test
    void coffeeDefaultsNullSizeAndRoastToMedium() {
        Beverage coffee = new Coffee(null, null);
        assertEquals("MEDIUM Roast Coffee - MEDIUM", coffee.getDescription());
        assertEquals(6.74, coffee.getCost(), DELTA);
    }

    @Test
    void teaCalculatesCostsForAllSizes() {
        assertEquals(4.99, new Tea(Size.SMALL, TeaType.CHAI).getCost(), DELTA);
        assertEquals(5.74, new Tea(Size.MEDIUM, TeaType.GREEN).getCost(), DELTA);
        assertEquals(6.49, new Tea(Size.LARGE, TeaType.HERBAL).getCost(), DELTA);
    }

    @Test
    void teaFormatsDescriptionWithTeaTypeAndSize() {
        Beverage tea = new Tea(Size.SMALL, TeaType.CHAI);
        assertEquals("CHAI Tea - SMALL", tea.getDescription());
    }

    @Test
    void teaDefaultsNullSizeToMediumAndNullTypeToBlack() {
        Beverage tea = new Tea(null, null);
        assertEquals("BLACK Tea - MEDIUM", tea.getDescription());
        assertEquals(5.74, tea.getCost(), DELTA);
    }

    @Test
    void steamerCalculatesCostsWithSizeAndMilkUpcharge() {
        assertEquals(3.99, new Steamer(Size.SMALL, MilkType.WHOLE).getCost(), DELTA);
        assertEquals(5.49, new Steamer(Size.MEDIUM, MilkType.OAT).getCost(), DELTA);
        assertEquals(6.34, new Steamer(Size.LARGE, MilkType.SOY).getCost(), DELTA);
    }

    @Test
    void steamerFormatsDescriptionWithMilkTypeAndSize() {
        Beverage steamer = new Steamer(Size.MEDIUM, MilkType.OAT);
        assertEquals("OAT Milk Steamer - MEDIUM", steamer.getDescription());
    }

    @Test
    void steamerDefaultsNullSizeToMediumAndNullMilkToWhole() {
        Beverage steamer = new Steamer(null, null);
        assertEquals("WHOLE Milk Steamer - MEDIUM", steamer.getDescription());
        assertEquals(4.74, steamer.getCost(), DELTA);
    }
}
