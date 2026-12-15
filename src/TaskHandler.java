import java.util.List;
import java.util.Optional;

public interface TaskHandler {
    List<Task> getTasks();
    boolean addTask(Task task);
    boolean isEnoughPlace();
    boolean deleteTask(int id);
    boolean isTaskPresent(int id);
    boolean isNoTasks();
    boolean updateStatus(int id, TaskStatus status);
}
