package patterns.adapter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.Level;

public final class Log4jAdapter implements AppLogger {

    static {
        Configurator.setRootLevel(Level.TRACE);
        System.setProperty("log4j2.configurationFile",
                "org/apache/logging/log4j/core/config/default-log4j2.xml");
    }

    private static final Logger LOG = LogManager.getLogger("MyApp");

    @Override public void trace(String msg) { LOG.trace(msg); }
    @Override public void debug(String msg) { LOG.debug(msg); }
    @Override public void log(String msg)   { LOG.info(msg); }
}