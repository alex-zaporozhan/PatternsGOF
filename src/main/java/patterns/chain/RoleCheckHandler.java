package patterns.chain;

class RoleCheckHandler implements Handler {
    private final String requiredRole;
    public RoleCheckHandler(String requiredRole) { this.requiredRole = requiredRole; }

    @Override public void handle(HttpRequest req) {
        if (!requiredRole.equals(req.userRole())) {
            throw new RuntimeException("403 Forbidden: need role " + requiredRole);
        }
        System.out.println("RoleCheck: role " + req.userRole() + " — Ok");
    }
}