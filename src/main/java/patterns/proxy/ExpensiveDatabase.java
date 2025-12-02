package patterns.proxy;

public class ExpensiveDatabase implements Database {
    //класс имитации DB на случай если сложности подключения к Postgress
    public ExpensiveDatabase() {
        System.out.println("Соединение с реальной БД... (тяжёлая инициализация)");
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {} // имитируем задержку
    }

    @Override
    public String query(String sql) {
        System.out.println("Выполняем настоящий запрос: " + sql);
        try { Thread.sleep(800); } catch (InterruptedException ignored) {}
        return "Результат для: " + sql;
    }
}