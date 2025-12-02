package patterns.proxy;

public class Main {
    public static void main(String[] args) {
        Database db = new LoggingCachingProxy(PostgresDatabase::new);
        // или имитация DB: LoggingCachingProxy.of(ExpensiveDatabase::new);

        db.query("SELECT version()");
        db.query("SELECT version()"); // мгновенно — из кэша!
        db.query("SELECT now()");
    }
}