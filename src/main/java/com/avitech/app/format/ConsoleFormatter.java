package com.avitech.app.format;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class ConsoleFormatter extends Formatter {

    private static final String DATE_PATTERN = "HH:mm:ss";
    private static final int LOG_LEVEL_VALUE = 800;
    private static final String LEVEL_FORMAT_PATTERN = "%-5s";
    private static final String RESULT_FORMAT_PATTERN = "%s[%s] %s - %s%n";
    private static final String NEW_LINE = "\n";
    private static final String EMPTY_TEXT = "";

    @Override
    public String format(LogRecord logRecord) {
        String time = new SimpleDateFormat(DATE_PATTERN).format(new Date(logRecord.getMillis()));
        String level = String.format(LEVEL_FORMAT_PATTERN, logRecord.getLevel().getName());
        String message = formatMessage(logRecord);
        String prefix = (logRecord.getLevel().intValue() >= LOG_LEVEL_VALUE) ? NEW_LINE : EMPTY_TEXT;
        return String.format(
                RESULT_FORMAT_PATTERN,
                prefix, time, level, message
        );
    }
}
