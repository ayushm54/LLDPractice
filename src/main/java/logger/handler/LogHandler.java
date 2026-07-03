package logger.handler;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import logger.appender.LogAppender;
import logger.enums.LogLevel;
import logger.model.LogMessage;
import lombok.Setter;

public abstract class LogHandler {

    @Setter
    protected LogHandler next;
    protected final List<LogAppender> appenders = new CopyOnWriteArrayList<>();

    public void subscribe(LogAppender observer) {
        appenders.add(observer);
    }

    public void notify(LogMessage message) {
        for (LogAppender appender : appenders) {
            appender.append(message);
        }
    }

    public void handle(LogMessage message) {
        if (canHandle(message.getLevel())) {
            notify(message);
        } else if (next != null) {
            next.handle(message);
        }
    }

    protected abstract boolean canHandle(LogLevel level);
}
