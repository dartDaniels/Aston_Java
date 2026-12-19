package Decorator;

public class MilkDecorator extends CoffeeDecorator {
    protected double cost = 20;

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + cost;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " with milk";
    }
}
