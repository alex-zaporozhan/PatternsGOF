package patterns.chain;

public class RequestProcessor {
    public static void main(String[] args) {
        Handler chain = new CorsHandler()
                .setNext(new RateLimitHandler())
                .setNext(new JwtAuthHandler())
                .setNext(new RoleCheckHandler("USER"))
                .setNext(new LoggingHandler())
                .setNext(new OrderControllerHandler());

        System.out.println("=== Normal request ===\n");
        try {
            chain.handle(new HttpRequest(
                    "POST", "/api/orders", "192.168.1.10",
                    "Bearer eyJhbGciOiJIUzI1NiJ9...", "USER", "{}"
            ));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== Attack from one IP===\n");
        for (int i = 0; i < 105; i++) {
            try {
                chain.handle(new HttpRequest("GET", "/ping", "8.8.8.8", null, "USER", ""));
            } catch (Exception ignored) {}
        }
    }
}