package logger.handler;

import logger.enums.LogLevel;

public class DebugLogHandler extends LogHandler {

    @Override
    protected boolean canHandle(LogLevel level) {
        return level == LogLevel.DEBUG;
    }

}
