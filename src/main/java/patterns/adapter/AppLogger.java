package patterns.adapter;

public interface AppLogger {
    void trace(String msg);
    void debug(String msg);
    void log(String msg);

    static AppLogger create() {
        return new Log4jAdapter();
    }
}