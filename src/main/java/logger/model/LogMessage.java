package logger.model;

import logger.enums.LogLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LogMessage {

    private LogLevel level;
    private String message;
    private Long timestamp;
}
