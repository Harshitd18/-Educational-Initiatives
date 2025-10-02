package exercise2.factory;

import exercise2.model.Task;
import exercise2.util.TimeValidator;
import exercise2.util.Logger;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class TaskFactory {
    private static final Logger logger = Logger.getInstance();
    
    public static Task createTask(String description, String startTimeStr, String endTimeStr, String priorityStr) {
        try {
            // Validate time format
            if (!TimeValidator.isValidTime(startTimeStr) || !TimeValidator.isValidTime(endTimeStr)) {
                throw new IllegalArgumentException("Invalid time format. Use HH:mm (24-hour format)");
            }
            
            LocalTime startTime = LocalTime.parse(startTimeStr);
            LocalTime endTime = LocalTime.parse(endTimeStr);
            
            // Validate time logic
            if (!startTime.isBefore(endTime)) {
                throw new IllegalArgumentException("Start time must be before end time");
            }
            
            Task.Priority priority;
            try {
                priority = Task.Priority.valueOf(priorityStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid priority. Use HIGH, MEDIUM, or LOW");
            }
            
            return new Task(description, startTime, endTime, priority);
            
        } catch (DateTimeParseException e) {
            logger.logError("Time parsing error: " + e.getMessage());
            throw new IllegalArgumentException("Invalid time format. Use HH:mm (24-hour format)");
        } catch (IllegalArgumentException e) {
            logger.logError("Validation error: " + e.getMessage());
            throw e;
        }
    }
}