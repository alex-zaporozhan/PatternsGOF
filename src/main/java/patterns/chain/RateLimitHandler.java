package patterns.chain;

class RateLimitHandler implements Handler {
    private final java.util.Map<String, java.util.concurrent.atomic.LongAdder>
            counters = new java.util.concurrent.ConcurrentHashMap<>();
    private final java.util.concurrent.atomic.AtomicLong
            minute = new java.util.concurrent.atomic
            .AtomicLong(System.currentTimeMillis() / 60_000);

    @Override public void handle(HttpRequest req) {
        long currentMinute = System.currentTimeMillis() / 60_000;
        if (currentMinute != minute.get()) {
            counters.clear();
            minute.set(currentMinute);
        }
        var counter = counters.computeIfAbsent(req.ip(),
                k -> new java.util.concurrent.atomic.LongAdder());
        counter.increment();
        if (counter.sum() > 100) {
            throw new RuntimeException("429 Too Many Requests от " + req.ip());
        }
        System.out.println("RateLimit: OK (" + counter.sum() + "/100)");
    }
}