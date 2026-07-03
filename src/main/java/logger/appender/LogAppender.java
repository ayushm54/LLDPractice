package logger.appender;

import logger.model.LogMessage;

public interface LogAppender {

    void append(LogMessage message);
}
