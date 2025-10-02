package exercise2.observer;

import exercise2.model.Task;

public interface Subject {
    void registerObserver(TaskConflictObserver observer);
    void removeObserver(TaskConflictObserver observer);
    void notifyObservers(Task task);
}