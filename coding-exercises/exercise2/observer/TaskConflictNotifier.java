package exercise2.observer;

import exercise2.model.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskConflictNotifier {
    private List<TaskObserver> observers;
    
    public TaskConflictNotifier() {
        observers = new ArrayList<>();
    }
    
    public void registerObserver(TaskObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(TaskObserver observer) {
        observers.remove(observer);
    }
    
    public void notifyObservers(Task newTask, Task existingTask) {
        for (TaskObserver observer : observers) {
            observer.onTaskConflict(newTask, existingTask);
        }
    }
}