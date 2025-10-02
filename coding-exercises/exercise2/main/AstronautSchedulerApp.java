// exercise2/main/AstronautSchedulerApp.java
package exercise2.main;

import exercise2.manager.ScheduleManager;
import exercise2.model.Task;
import exercise2.factory.TaskFactory;
import exercise2.observer.TaskObserver;
import exercise2.util.Logger;

import java.util.List;
import java.util.Scanner;

public class AstronautSchedulerApp implements TaskObserver {
    private ScheduleManager scheduleManager;
    private Scanner scanner;
    private Logger logger;
    private boolean running;
    
    public AstronautSchedulerApp() {
        scheduleManager = ScheduleManager.getInstance();
        scheduleManager.addObserver(this);
        scanner = new Scanner(System.in);
        logger = Logger.getInstance();
        running = true;
    }
    
    @Override
    public void onTaskConflict(Task newTask, Task existingTask) {
        System.out.println("\n⚠️  CONFLICT DETECTED!");
        System.out.println("New task: " + newTask.getDescription());
        System.out.println("Conflicts with: " + existingTask.getDescription());
        System.out.println("Please choose a different time slot.\n");
    }
    
    public void start() {
        logger.logInfo("Astronaut Daily Schedule Organizer started");
        displayWelcomeMessage();
        
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();
            
            try {
                handleMenuChoice(choice);
            } catch (Exception e) {
                logger.logError("Unexpected error: " + e.getMessage());
                System.out.println("An unexpected error occurred. Please try again.");
            }
        }
        
        scanner.close();
        logger.logInfo("Astronaut Daily Schedule Organizer stopped");
    }
    
    private void displayWelcomeMessage() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("      ASTRONAUT DAILY SCHEDULE ORGANIZER");
        System.out.println("=".repeat(60));
        System.out.println("Welcome to your daily schedule management system!");
        System.out.println("Manage your tasks efficiently with conflict detection");
        System.out.println("and priority-based organization.\n");
    }
    
    private void displayMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("MAIN MENU");
        System.out.println("-".repeat(40));
        System.out.println("1. Add New Task");
        System.out.println("2. Remove Task");
        System.out.println("3. Edit Task");
        System.out.println("4. View All Tasks");
        System.out.println("5. View Tasks by Priority");
        System.out.println("6. Mark Task as Completed");
        System.out.println("7. View Completed Tasks");
        System.out.println("8. View Pending Tasks");
        System.out.println("9. Clear All Tasks");
        System.out.println("0. Exit");
        System.out.print("Enter your choice (0-9): ");
    }
    
    private void handleMenuChoice(String choice) {
        switch (choice) {
            case "1":
                addTask();
                break;
            case "2":
                removeTask();
                break;
            case "3":
                editTask();
                break;
            case "4":
                viewAllTasks();
                break;
            case "5":
                viewTasksByPriority();
                break;
            case "6":
                markTaskCompleted();
                break;
            case "7":
                viewCompletedTasks();
                break;
            case "8":
                viewPendingTasks();
                break;
            case "9":
                clearAllTasks();
                break;
            case "0":
                exitApplication();
                break;
            default:
                System.out.println("Invalid choice. Please enter a number between 0 and 9.");
        }
    }
    
    private void addTask() {
        System.out.println("\n--- ADD NEW TASK ---");
        
        System.out.print("Enter task description: ");
        String description = scanner.nextLine().trim();
        
        if (description.isEmpty()) {
            System.out.println("Error: Task description cannot be empty.");
            return;
        }
        
        System.out.print("Enter start time (HH:mm, 24-hour format): ");
        String startTime = scanner.nextLine().trim();
        
        System.out.print("Enter end time (HH:mm, 24-hour format): ");
        String endTime = scanner.nextLine().trim();
        
        System.out.print("Enter priority (HIGH, MEDIUM, LOW): ");
        String priority = scanner.nextLine().trim();
        
        try {
            Task task = TaskFactory.createTask(description, startTime, endTime, priority);
            scheduleManager.addTask(task);
            System.out.println("✅ Task added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    private void removeTask() {
        System.out.println("\n--- REMOVE TASK ---");
        viewAllTasks();
        
        System.out.print("Enter task description to remove: ");
        String description = scanner.nextLine().trim();
        
        if (scheduleManager.removeTask(description)) {
            System.out.println("✅ Task removed successfully!");
        } else {
            System.out.println("❌ Task not found!");
        }
    }
    
    private void editTask() {
        System.out.println("\n--- EDIT TASK ---");
        viewAllTasks();
        
        System.out.print("Enter description of task to edit: ");
        String oldDescription = scanner.nextLine().trim();
        
        System.out.print("Enter new description: ");
        String newDescription = scanner.nextLine().trim();
        
        System.out.print("Enter new start time (HH:mm): ");
        String newStartTime = scanner.nextLine().trim();
        
        System.out.print("Enter new end time (HH:mm): ");
        String newEndTime = scanner.nextLine().trim();
        
        System.out.print("Enter new priority (HIGH, MEDIUM, LOW): ");
        String newPriority = scanner.nextLine().trim();
        
        try {
            Task updatedTask = TaskFactory.createTask(newDescription, newStartTime, newEndTime, newPriority);
            if (scheduleManager.editTask(oldDescription, updatedTask)) {
                System.out.println("✅ Task edited successfully!");
            } else {
                System.out.println("❌ Failed to edit task. Please check for conflicts.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    private void viewAllTasks() {
        System.out.println("\n--- ALL TASKS ---");
        List<Task> tasks = scheduleManager.getAllTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }
    
    private void viewTasksByPriority() {
        System.out.println("\n--- TASKS BY PRIORITY ---");
        System.out.print("Enter priority to filter (HIGH, MEDIUM, LOW): ");
        String priorityStr = scanner.nextLine().trim().toUpperCase();
        
        try {
            Task.Priority priority = Task.Priority.valueOf(priorityStr);
            List<Task> tasks = scheduleManager.getTasksByPriority(priority);
            
            if (tasks.isEmpty()) {
                System.out.println("No tasks found with priority: " + priority);
            } else {
                System.out.println("Tasks with priority " + priority + ":");
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Invalid priority. Please use HIGH, MEDIUM, or LOW.");
        }
    }
    
    private void markTaskCompleted() {
        System.out.println("\n--- MARK TASK COMPLETED ---");
        List<Task> pendingTasks = scheduleManager.getPendingTasks();
        
        if (pendingTasks.isEmpty()) {
            System.out.println("No pending tasks available.");
            return;
        }
        
        System.out.println("Pending Tasks:");
        for (int i = 0; i < pendingTasks.size(); i++) {
            System.out.println((i + 1) + ". " + pendingTasks.get(i));
        }
        
        System.out.print("Enter task description to mark as completed: ");
        String description = scanner.nextLine().trim();
        
        scheduleManager.markTaskCompleted(description);
        System.out.println("✅ Task marked as completed!");
    }
    
    private void viewCompletedTasks() {
        System.out.println("\n--- COMPLETED TASKS ---");
        List<Task> completedTasks = scheduleManager.getCompletedTasks();
        
        if (completedTasks.isEmpty()) {
            System.out.println("No completed tasks.");
        } else {
            for (int i = 0; i < completedTasks.size(); i++) {
                System.out.println((i + 1) + ". " + completedTasks.get(i));
            }
        }
    }
    
    private void viewPendingTasks() {
        System.out.println("\n--- PENDING TASKS ---");
        List<Task> pendingTasks = scheduleManager.getPendingTasks();
        
        if (pendingTasks.isEmpty()) {
            System.out.println("No pending tasks. Great job!");
        } else {
            for (int i = 0; i < pendingTasks.size(); i++) {
                System.out.println((i + 1) + ". " + pendingTasks.get(i));
            }
        }
    }
    
    private void clearAllTasks() {
        System.out.print("\nAre you sure you want to clear all tasks? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("yes") || confirmation.equals("y")) {
            scheduleManager.clearAllTasks();
            System.out.println("✅ All tasks cleared!");
        } else {
            System.out.println("Operation cancelled.");
        }
    }
    
    private void exitApplication() {
        System.out.print("\nAre you sure you want to exit? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("yes") || confirmation.equals("y")) {
            running = false;
            System.out.println("Thank you for using Astronaut Daily Schedule Organizer!");
            System.out.println("Goodbye! 🚀");
        }
    }
    
    public static void main(String[] args) {
        AstronautSchedulerApp app = new AstronautSchedulerApp();
        app.start();
    }
}