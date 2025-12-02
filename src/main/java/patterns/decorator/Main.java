package patterns.decorator;

public class Main {
    public static void main(String[] args) {
        Coffee[] orders = {
                new SimpleCoffee(),
                new Milk(new SimpleCoffee()),
                new Syrup(new Milk(new SimpleCoffee())),
                new WhippedCream(new Syrup(new Milk(new SimpleCoffee()))),
                new Syrup((new SimpleCoffee()))
        };

        for (Coffee c : orders) {
            String template = """
                ═══════════════════════════
                  %-36s                                      
                  Цена: %8.0f ₽                      
                """;

            System.out.printf(template, c.description(), c.cost());
            System.out.println();
        }
    }
}