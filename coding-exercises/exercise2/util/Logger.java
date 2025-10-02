package exercise2.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static Logger instance;
    private final DateTimeFormatter formatter;
    
    private Logger() {
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }
    
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    public void logInfo(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[INFO][" + timestamp + "] " + message);
    }
    
    public void logError(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[ERROR][" + timestamp + "] " + message);
    }
    
    public void logWarning(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[WARN][" + timestamp + "] " + message);
    }
    
    public void logDebug(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[DEBUG][" + timestamp + "] " + message);
    }
}