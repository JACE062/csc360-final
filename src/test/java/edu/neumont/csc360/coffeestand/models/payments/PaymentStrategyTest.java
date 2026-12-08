package edu.neumont.csc360.coffeestand.models.payments;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.neumont.csc360.coffeestand.models.Beverage;
import edu.neumont.csc360.coffeestand.models.Coffee;
import edu.neumont.csc360.coffeestand.models.MilkType;
import edu.neumont.csc360.coffeestand.models.RoastType;
import edu.neumont.csc360.coffeestand.models.Size;
import edu.neumont.csc360.coffeestand.models.decorators.MilkDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupDecorator;
import edu.neumont.csc360.coffeestand.models.decorators.SyrupType;

class PaymentStrategyTest {

    @Test
    void cashPaymentHandlesExactChangeOverpaymentAndDeclines() {
        CashPayment exact = new CashPayment(6.74);
        assertEquals("Cash Payment", exact.getMethodName());
        PaymentResult exactResult = exact.pay(6.74);
        assertTrue(exactResult.success());
        assertTrue(exactResult.message().contains("$0.00"));

        CashPayment over = new CashPayment(10.00);
        PaymentResult overResult = over.pay(6.74);
        assertTrue(overResult.success());
        assertTrue(overResult.message().contains("$3.26"));

        CashPayment shortCash = new CashPayment(5.00);
        assertFalse(shortCash.pay(6.74).success());
        assertFalse(shortCash.pay(0.0).success());
        assertFalse(shortCash.pay(-2.50).success());
    }

    @Test
    void cardPaymentAcceptsValidFormatsAndMasksCardNumber() {
        CardPayment plain = new CardPayment("1234567812345678");
        assertEquals("Card Payment", plain.getMethodName());
        PaymentResult plainResult = plain.pay(8.99);
        assertTrue(plainResult.success());
        assertTrue(plainResult.message().contains("****-****-****-5678"));
        assertTrue(plainResult.message().contains("$8.99"));

        CardPayment dashed = new CardPayment("1234-5678-1234-5678");
        assertTrue(dashed.pay(5.99).success());

        CardPayment spaced = new CardPayment("1234 5678 1234 5678");
        assertTrue(spaced.pay(5.99).success());
    }

    @Test
    void cardPaymentDeclinesInvalidCardNumbersAndAmounts() {
        assertFalse(new CardPayment(null).pay(5.99).success());
        assertFalse(new CardPayment("").pay(5.99).success());
        assertFalse(new CardPayment("1234").pay(5.99).success());
        assertFalse(new CardPayment("12345678123456789").pay(5.99).success());
        assertFalse(new CardPayment("123456781234abcd").pay(5.99).success());
        assertFalse(new CardPayment("1234567812345678").pay(0.0).success());
        assertFalse(new CardPayment("1234567812345678").pay(-1.0).success());
    }

    @Test
    void loyaltyPointsPaymentDeductsPointsAndHandlesEdgeCases() {
        LoyaltyPointsPayment account = new LoyaltyPointsPayment(1000);
        assertEquals("Loyalty Points Payment", account.getMethodName());

        PaymentResult first = account.pay(8.99);
        assertTrue(first.success());
        assertTrue(first.message().contains("Remaining Points: 101"));

        PaymentResult second = account.pay(2.00);
        assertFalse(second.success());

        LoyaltyPointsPayment exact = new LoyaltyPointsPayment(599);
        PaymentResult exactResult = exact.pay(5.99);
        assertTrue(exactResult.success());
        assertTrue(exactResult.message().contains("Remaining Points: 0"));

        LoyaltyPointsPayment fractional = new LoyaltyPointsPayment(750);
        PaymentResult fractionalResult = fractional.pay(7.25);
        assertTrue(fractionalResult.success());
        assertTrue(fractionalResult.message().contains("Remaining Points: 25"));

        assertFalse(new LoyaltyPointsPayment(0).pay(1.00).success());
        assertFalse(new LoyaltyPointsPayment(-50).pay(1.00).success());
        assertFalse(account.pay(0.0).success());
        assertFalse(account.pay(-3.00).success());
    }

    @Test
    void checkoutValidatesStateAndAllowsSwappingStrategiesAtRuntime() {
        Checkout checkout = new Checkout();
        Beverage drink = new SyrupDecorator(
            new MilkDecorator(new Coffee(Size.LARGE, RoastType.DARK), MilkType.OAT),
            SyrupType.VANILLA
        ); // 7.49 + 0.75 + 0.50 = 8.74

        assertThrows(IllegalArgumentException.class, () -> checkout.setPaymentStrategy(null));
        assertThrows(IllegalStateException.class, () -> checkout.payForBeverage(drink));

        checkout.setPaymentStrategy(new CashPayment(20.00));
        assertThrows(IllegalArgumentException.class, () -> checkout.payForBeverage(null));

        // Attempt insufficient loyalty points -> declined
        checkout.setPaymentStrategy(new LoyaltyPointsPayment(500));
        assertFalse(checkout.payForBeverage(drink).success());

        // Swap strategy at runtime to valid card -> approved
        checkout.setPaymentStrategy(new CardPayment("4111-1111-1111-9999"));
        PaymentResult cardResult = checkout.payForBeverage(drink);
        assertTrue(cardResult.success());
        assertTrue(cardResult.message().contains("****-****-****-9999"));
        assertTrue(cardResult.message().contains("$8.74"));

        // Swap strategy at runtime to cash -> approved
        checkout.setPaymentStrategy(new CashPayment(10.00));
        PaymentResult cashResult = checkout.payForBeverage(drink);
        assertTrue(cashResult.success());
        assertTrue(cashResult.message().contains("$1.26"));
    }
}
