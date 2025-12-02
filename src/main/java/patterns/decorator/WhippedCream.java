package patterns.decorator;

public final class WhippedCream extends CoffeeDecorator {
    public WhippedCream(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String description() {
        return coffee.description() + " со взбитыми сливками";
    }

    @Override
    public double cost() {
        return coffee.cost() + 40.0;
    }
}