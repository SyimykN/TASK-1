import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskHandlerImpl implements TaskHandler {
    private static final int MAX_NUMBER_OF_TASKS = 100;
    private List<Task> tasks = new ArrayList<>(MAX_NUMBER_OF_TASKS);

    @Override
    public boolean addTask(Task task) {
        if (!isEnoughPlace()) {
            return false;
        }

        return tasks.add(task);
    }

    @Override
    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    @Override
    public boolean deleteTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    @Override
    public boolean isEnoughPlace() {
        return tasks.size() < MAX_NUMBER_OF_TASKS;
    }

    @Override
    public boolean isNoTasks() {
        return tasks.isEmpty();
    }

    @Override
    public boolean isTaskPresent(int id) {
        return tasks.stream().anyMatch((task) -> task.getId() == id);
    }

    @Override
    public boolean updateStatus(int id, TaskStatus status) {
        Optional<Task> taskToUpdateStatus = tasks.stream().filter(task -> task.getId() == id).findFirst();
        if (taskToUpdateStatus.isEmpty()) {
            return false;
        }
        taskToUpdateStatus.ifPresent(task -> task.setStatus(status));
        return true;
    }
}
