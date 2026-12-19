package Decorator;

public class Espresso implements Coffee {
    protected double cost = 100;
    protected String description = "Espresso";

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
