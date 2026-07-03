package logger.appender;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import logger.formatter.LogFormatter;
import logger.model.LogMessage;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FileLogAppender implements LogAppender {

    private final LogFormatter formatter;
    private final BufferedWriter writer;

    public FileLogAppender(LogFormatter formatter, String fileName) {
        this.formatter = formatter;
        try {
            this.writer = new BufferedWriter(new FileWriter(fileName, true));
        } catch (IOException e) {
            throw new RuntimeException("Failed to open log file", e);
        }
    }

    @Override
    public synchronized void append(LogMessage message) {
        try {
            writer.write(formatter.format(message));
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized void close() {
        try {
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
