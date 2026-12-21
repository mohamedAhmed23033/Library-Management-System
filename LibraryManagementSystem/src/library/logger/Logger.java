package library.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pattern 1/5 - Singleton Pattern:
 * Guarantees a single shared Logger instance across the whole application.
 */
public class Logger {

    private static volatile Logger instance;
    private final List<String> logs;
    private final DateTimeFormatter formatter;

    private Logger() {
        this.logs = new ArrayList<>();
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public synchronized void log(String message) {
        String entry = "[" + LocalDateTime.now().format(formatter) + "] " + message;
        logs.add(entry);
        System.out.println(entry);
    }

    public synchronized List<String> getLogs() {
        return Collections.unmodifiableList(logs);
    }
}
