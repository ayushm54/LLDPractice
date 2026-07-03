package logger.formatter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import logger.model.LogMessage;

public class JsonLogFormatter implements LogFormatter {

    private static final DateTimeFormatter dateFormatter
            = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public String format(LogMessage message) {
        String formattedTime = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(message.getTimestamp()), ZoneId.systemDefault())
                .format(dateFormatter);
        return String.format("{\"timestamp\": %s, \"level\": [%s], \"message\": %s}",
                formattedTime, message.getLevel().name(), message.getMessage());
    }
}
