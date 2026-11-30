package edu.neumont.csc360.coffeestand.models;

public enum Size {
    SMALL(0.00),
    MEDIUM(0.75),
    LARGE(1.50);

    private final double upcharge;

    Size(double upcharge) {
        this.upcharge = upcharge;
    }

    public double getUpcharge() {
        return upcharge;
    }
}
