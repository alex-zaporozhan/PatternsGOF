package patterns.chain;

class OrderControllerHandler implements Handler {
    @Override public void handle(HttpRequest req) {
        if (req.path().equals("/api/orders")) {
            System.out.println("OrderController: create an order...");
            System.out.println("Order created successfully!");
        }
    }
}