package logger;

import logger.enums.LogLevel;
import logger.handler.LogHandler;
import logger.model.LogMessage;

public class Logger {

    private static volatile Logger LOGGER = null;

    private LogHandler handlerChain;

    private Logger() {
        handlerChain = LogHandlerConfig.build();
    }

    public static Logger getLogger() {
        if (LOGGER == null) {
            // To make thread safe
            synchronized (Logger.class) {
                // check again as multiple threads can reach above step
                if (LOGGER == null) {
                    LOGGER = new Logger();
                }
            }
        }
        return LOGGER;
    }

    public void log(LogLevel level, String message) {
        LogMessage logMessage = new LogMessage(level, message, System.currentTimeMillis());
        handlerChain.handle(logMessage);
    }

    public void debug(String message) {
        log(LogLevel.DEBUG, message);
    }

    public void info(String message) {
        log(LogLevel.INFO, message);
    }

    public void warn(String message) {
        log(LogLevel.WARN, message);
    }

    public void error(String message) {
        log(LogLevel.ERROR, message);
    }

    public void fatal(String message) {
        log(LogLevel.FATAL, message);
    }
}
