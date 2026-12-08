package edu.neumont.csc360.coffeestand.models.payments;

import edu.neumont.csc360.coffeestand.models.Beverage;

// Context - Stores and applies Concrete Payment Strategies (Strategy Pattern)
public class Checkout {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        if (paymentStrategy == null) {
            throw new IllegalArgumentException("paymentStrategy cannot be null");
        }
        this.paymentStrategy = paymentStrategy;
    }

    public PaymentResult payForBeverage(Beverage beverage) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("paymentStrategy is not set");
        } else if (beverage == null) {
            throw new IllegalArgumentException("beverage cannot be null");
        }
        return paymentStrategy.pay(beverage.getCost());
    }


}
