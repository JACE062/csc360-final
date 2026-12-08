package edu.neumont.csc360.coffeestand.models.payments;

// Concrete Strategy - Implements algorithm for this Payment Strategy (Strategy Pattern)
public class CashPayment implements PaymentStrategy {
    private final double cashTendered;

    public CashPayment(double cashTendered) {
        this.cashTendered = cashTendered;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (amount <= 0) {
            return new PaymentResult(false, "Payment amount must be greater than zero");
        }
        if (cashTendered < amount) {
            return new PaymentResult(false, "Not enough cash tendered to cover transaction");
        } else {
            double change = cashTendered - amount;
            return new PaymentResult(true, String.format("Cash Payment Completed - Change: $%.2f", change));
        }
    }

    @Override
    public String getMethodName() {
        return "Cash Payment";
    }
    
}
