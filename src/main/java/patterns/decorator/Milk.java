package patterns.decorator;

public final class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String description() {
        return coffee.description() + " с молоком";
    }

    @Override
    public double cost() {
        return coffee.cost() + 30.0;
    }
}