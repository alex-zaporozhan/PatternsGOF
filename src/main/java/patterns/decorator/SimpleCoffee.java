package patterns.decorator;

public record SimpleCoffee() implements Coffee {
    public String description() { return "Простой кофе"; }
    public double cost()        { return 100.0; }
}