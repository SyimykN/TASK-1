import java.util.ArrayList;
import java.util.List;

public class TaskHandler {
    private static final int MAX_NUMBER_OF_TASKS = 100;
    private List<Task> tasks = new ArrayList<>(MAX_NUMBER_OF_TASKS);

    public boolean addTask(Task task) {
        if (!isEnoughPlace()) {
            return false;
        }

        return tasks.add(task);
    }

    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    public boolean deleteTask(Task task) {
        return tasks.remove(task);
    }

    public Task getTaskById(int id) {
        for (Task task: tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public boolean isEnoughPlace() {
        return tasks.size() < MAX_NUMBER_OF_TASKS;
    }

    public boolean isNoTasks() {
        return tasks.isEmpty();
    }
}
