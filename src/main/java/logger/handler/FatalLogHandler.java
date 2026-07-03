package logger.handler;

import logger.enums.LogLevel;

public class FatalLogHandler extends LogHandler {

    @Override
    protected boolean canHandle(LogLevel level) {
        return level == LogLevel.FATAL;
    }

}
