package edu.neumont.csc360.coffeestand.models.payments;

// Strategy Interface - Defines contract for payment method strategies (Strategy Pattern)
public interface PaymentStrategy {
    PaymentResult pay(double amount);

    String getMethodName();
}
