package exercise2.util;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TimeValidator {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    
    public static boolean isValidTime(String timeStr) {
        try {
            LocalTime.parse(timeStr, TIME_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    public static boolean isValidTimeRange(String startTimeStr, String endTimeStr) {
        if (!isValidTime(startTimeStr) || !isValidTime(endTimeStr)) {
            return false;
        }
        
        LocalTime startTime = LocalTime.parse(startTimeStr, TIME_FORMATTER);
        LocalTime endTime = LocalTime.parse(endTimeStr, TIME_FORMATTER);
        
        return startTime.isBefore(endTime);
    }
}
