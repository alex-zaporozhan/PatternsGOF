package patterns.chain;

@FunctionalInterface
public interface Handler {
    void handle(HttpRequest request);

    default Handler setNext(Handler next) {
        return request -> {
            this.handle(request);
            next.handle(request);
        };
    }
}