package edu.neumont.csc360.coffeestand.models.payments;

// Concrete Strategy - Implements algorithm for this Payment Strategy (Strategy Pattern)
public class CardPayment implements PaymentStrategy {
    private final String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (amount <= 0) {
            return new PaymentResult(false, "Payment amount must be greater than zero");
        }
        if (cardNumber == null) {
            return new PaymentResult(false, "Invalid card number: must be 16 digits");
        }
        String digitsOnly = cardNumber.replaceAll("[\\s-]", "");
        if (!digitsOnly.matches("\\d{16}")) {
            return new PaymentResult(false, "Invalid card number: must be 16 digits");
        }
        String maskedCard = "****-****-****-" + digitsOnly.substring(12);
        return new PaymentResult(true, String.format("Card Payment Completed (%s) - Charged: $%.2f", maskedCard, amount));
    }

    @Override
    public String getMethodName() {
        return "Card Payment";    
    }
    
}
