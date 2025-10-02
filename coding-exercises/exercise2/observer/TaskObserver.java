package exercise2.observer;

import exercise2.model.Task;

public interface TaskObserver {
    void onTaskConflict(Task newTask, Task existingTask);
}
