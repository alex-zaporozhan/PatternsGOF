package patterns.proxy;
import java.util.concurrent.ConcurrentHashMap;

public class LoggingCachingProxy implements Database {
    //принимаем Supplier — "конструктор" тяжёлого объекта
    private final java.util.function.Supplier<Database> realDatabaseSupplier;
    private Database realDatabase; // ленивая инициализация
    private final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();

    public LoggingCachingProxy(java.util.function.Supplier<Database> realDatabaseSupplier) {
        System.out.println("Создаём прокси (лёгкий и быстрый!)");
        this.realDatabaseSupplier = realDatabaseSupplier;
        this.realDatabase = null; // пока не создаём тяжёлый объект
    }

    // Удобный статический фабричный метод (как в реальных библиотеках)
    public static LoggingCachingProxy of(java.util.function.Supplier<Database> supplier) {
        return new LoggingCachingProxy(supplier);
    }

    // Ленивое получение реального объекта
    private Database getRealDatabase() {
        if (realDatabase == null) {
            System.out.println("ПРОКСИ → Первый запрос! Создаём тяжёлый объект...");
            realDatabase = realDatabaseSupplier.get(); // ← ТУТ ВЫЗЫВАЕТСЯ КОНСТРУКТОР!
        }
        return realDatabase;
    }

    @Override
    public String query(String sql) {
        System.out.println("ПРОКСИ → Запрос: " + sql);

        // 1. Кэш
        if (cache.containsKey(sql)) {
            System.out.println("ПРОКСИ → Из кэша!");
            return cache.get(sql);
        }

        // 2. Делегируем в настоящий объект (только при первом вызове создастся!)
        String result = getRealDatabase().query(sql);

        // 3. Сохраняем в кэш
        cache.put(sql, result);
        System.out.println("ПРОКСИ → Результат закэширован");

        return result;
    }
}