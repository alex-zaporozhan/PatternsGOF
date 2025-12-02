package patterns.chain;

public record HttpRequest(
        String method,
        String path,
        String ip,
        String jwtToken,
        String userRole,
        String body
) {}