package edu.neumont.csc360.coffeestand.models.payments;

// Concrete Strategy - Implements algorithm for this Payment Strategy (Strategy Pattern)
public class LoyaltyPointsPayment implements PaymentStrategy{
    private int loyaltyPointsTotal;

    public LoyaltyPointsPayment(int loyaltyPointsTotal) {
        this.loyaltyPointsTotal = loyaltyPointsTotal;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (amount <= 0) {
            return new PaymentResult(false, "Payment amount must be greater than zero");
        }
        int pointsRequired = (int) Math.round(amount * 100);
        if (loyaltyPointsTotal <= 0 ||  loyaltyPointsTotal < pointsRequired) {
            return new PaymentResult(false, "Not enough loyalty points to cover transaction");
        } else {
            
            int remainingPoints =  loyaltyPointsTotal - pointsRequired;
            loyaltyPointsTotal = remainingPoints;
            return new PaymentResult(true, "Loyalty Points Payment Completed - Remaining Points: " + remainingPoints);
        }
    }

    @Override
    public String getMethodName() {
        return "Loyalty Points Payment";
    }
    
}
