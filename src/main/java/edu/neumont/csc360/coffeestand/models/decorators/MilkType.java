package edu.neumont.csc360.coffeestand.models.decorators;

public enum MilkType {
    WHOLE(0.00),
    OAT(0.75),
    ALMOND(0.80),
    SOY(0.85);

    private final double cost;

    MilkType(double cost) {
        this.cost = cost;
    }

    public double getCost() {
        return cost;
    }
}
