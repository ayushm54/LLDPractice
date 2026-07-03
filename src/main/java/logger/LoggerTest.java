package logger;

import logger.appender.ConsoleLogAppender;
import logger.appender.FileLogAppender;
import logger.enums.LogLevel;
import logger.formatter.JsonLogFormatter;
import logger.formatter.PlainLogFormatter;

public class LoggerTest {

    public static void main(String[] args) {
        Logger logger = Logger.getLogger();
        LogHandlerConfig.addAppenderForLevel(LogLevel.INFO,
                new ConsoleLogAppender(new PlainLogFormatter()));
        LogHandlerConfig.addAppenderForLevel(LogLevel.ERROR,
                new ConsoleLogAppender(new PlainLogFormatter()));
        LogHandlerConfig.addAppenderForLevel(LogLevel.ERROR,
                new FileLogAppender(new JsonLogFormatter(), "log.txt"));

        logger.info("Info Message 1");
        logger.info("Info Message 2");
        logger.error("Error Message 1");
        logger.error("Error Message 2");
    }
}
