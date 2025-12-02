package patterns.chain;

class JwtAuthHandler implements Handler {
    @Override public void handle(HttpRequest req) {
        if (req.jwtToken() == null || !req.jwtToken().startsWith("Bearer eyJ")) {
            throw new RuntimeException("401 Unauthorized");
        }
        System.out.println("JWT: is valid");
    }
}