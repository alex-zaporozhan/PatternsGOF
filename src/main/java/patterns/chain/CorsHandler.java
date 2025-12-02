package patterns.chain;

class CorsHandler implements Handler {
    @Override public void handle(HttpRequest req) {
        System.out.println("CORS: Allow-Origin: *");
    }
}