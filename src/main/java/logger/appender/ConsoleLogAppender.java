package logger.appender;

import logger.formatter.LogFormatter;
import logger.model.LogMessage;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ConsoleLogAppender implements LogAppender {

    private final LogFormatter formatter;

    @Override
    public void append(LogMessage message) {
        System.out.println(formatter.format(message));
    }
}
