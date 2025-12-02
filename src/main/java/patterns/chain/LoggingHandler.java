package patterns.chain;

class LoggingHandler implements Handler {
    @Override public void handle(HttpRequest req) {
        System.out.printf("LOG → %s %s от %s%n", req.method(), req.path(), req.ip());
    }
}