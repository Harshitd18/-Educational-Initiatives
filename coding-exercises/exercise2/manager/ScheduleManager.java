package exercise2.manager;

import exercise2.model.Task;
import exercise2.util.Logger;
import exercise2.observer.TaskObserver;
import exercise2.observer.TaskConflictNotifier;

import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks;
    private TaskConflictNotifier conflictNotifier;
    private Logger logger;
    
    private ScheduleManager() {
        tasks = new ArrayList<>();
        conflictNotifier = new TaskConflictNotifier();
        logger = Logger.getInstance();
    }
    
    public static synchronized ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }
    
    public void addObserver(TaskObserver observer) {
        conflictNotifier.registerObserver(observer);
    }
    
    public void addTask(Task task) {
        try {
            // Check for conflicts
            for (Task existingTask : tasks) {
                if (task.overlapsWith(existingTask)) {
                    conflictNotifier.notifyObservers(task, existingTask);
                    logger.logError("Task conflict detected: " + task.getDescription() + 
                                  " conflicts with " + existingTask.getDescription());
                    return;
                }
            }
            
            tasks.add(task);
            Collections.sort(tasks, Comparator.comparing(Task::getStartTime));
            logger.logInfo("Task added successfully: " + task.getDescription());
            
        } catch (Exception e) {
            logger.logError("Error adding task: " + e.getMessage());
        }
    }
    
    public boolean removeTask(String description) {
        Optional<Task> taskToRemove = tasks.stream()
                .filter(task -> task.getDescription().equalsIgnoreCase(description))
                .findFirst();
                
        if (taskToRemove.isPresent()) {
            tasks.remove(taskToRemove.get());
            logger.logInfo("Task removed successfully: " + description);
            return true;
        } else {
            logger.logError("Task not found: " + description);
            return false;
        }
    }
    
    public boolean editTask(String oldDescription, Task updatedTask) {
        Optional<Task> existingTask = tasks.stream()
                .filter(task -> task.getDescription().equalsIgnoreCase(oldDescription))
                .findFirst();
                
        if (existingTask.isPresent()) {
            // Remove old task temporarily
            Task task = existingTask.get();
            tasks.remove(task);
            
            // Check if updated task conflicts with others
            for (Task otherTask : tasks) {
                if (updatedTask.overlapsWith(otherTask)) {
                    // Add back the original task
                    tasks.add(task);
                    Collections.sort(tasks, Comparator.comparing(Task::getStartTime));
                    conflictNotifier.notifyObservers(updatedTask, otherTask);
                    logger.logError("Cannot edit task: conflict detected");
                    return false;
                }
            }
            
            // Add updated task
            tasks.add(updatedTask);
            Collections.sort(tasks, Comparator.comparing(Task::getStartTime));
            logger.logInfo("Task edited successfully: " + updatedTask.getDescription());
            return true;
        } else {
            logger.logError("Task not found for editing: " + oldDescription);
            return false;
        }
    }
    
    public void markTaskCompleted(String description) {
        tasks.stream()
                .filter(task -> task.getDescription().equalsIgnoreCase(description))
                .findFirst()
                .ifPresent(task -> {
                    task.setCompleted(true);
                    logger.logInfo("Task marked as completed: " + description);
                });
    }
    
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
    
    public List<Task> getTasksByPriority(Task.Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }
    
    public List<Task> getCompletedTasks() {
        return tasks.stream()
                .filter(Task::isCompleted)
                .collect(Collectors.toList());
    }
    
    public List<Task> getPendingTasks() {
        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .collect(Collectors.toList());
    }
    
    public void clearAllTasks() {
        tasks.clear();
        logger.logInfo("All tasks cleared");
    }
}