package Decorator;

public class SugarDecorator extends CoffeeDecorator {
    protected double cost = 20;

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + cost;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " with sugar";
    }
}
