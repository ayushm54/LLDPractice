package logger;

import logger.appender.LogAppender;
import logger.enums.LogLevel;
import logger.handler.DebugLogHandler;
import logger.handler.ErrorLogHandler;
import logger.handler.FatalLogHandler;
import logger.handler.InfoLogHandler;
import logger.handler.LogHandler;
import logger.handler.WarnLogHandler;

public class LogHandlerConfig {

    private static final LogHandler debug = new DebugLogHandler();
    private static final LogHandler info = new InfoLogHandler();
    private static final LogHandler warn = new WarnLogHandler();
    private static final LogHandler error = new ErrorLogHandler();
    private static final LogHandler fatal = new FatalLogHandler();

    // build the handler chain and return the chain start
    public static LogHandler build() {
        debug.setNext(info);
        info.setNext(warn);
        warn.setNext(error);
        error.setNext(fatal);

        return debug;
    }

    public static void addAppenderForLevel(LogLevel level, LogAppender appender) {
        switch (level) {
            case DEBUG ->
                debug.subscribe(appender);
            case INFO ->
                info.subscribe(appender);
            case WARN ->
                warn.subscribe(appender);
            case ERROR ->
                error.subscribe(appender);
            case FATAL ->
                fatal.subscribe(appender);
        }
    }
}
