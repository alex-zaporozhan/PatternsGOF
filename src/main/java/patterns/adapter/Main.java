package patterns.adapter;

public class Main {
    public static void main(String[] args) {
        AppLogger logger = AppLogger.create();

        logger.trace("This run on JDK 25!");
        logger.debug("Debug is running!");
        logger.log("This is a normal log!");
    }
}