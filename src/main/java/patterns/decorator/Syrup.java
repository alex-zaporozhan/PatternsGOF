package patterns.decorator;

public final class Syrup extends CoffeeDecorator {
    public Syrup(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String description() {
        return coffee.description() + " с карамельным сиропом";
    }

    @Override
    public double cost() {
        return coffee.cost() + 50.0;
    }
}