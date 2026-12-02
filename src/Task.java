import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private static int tasksCount = 0;
    private final int id;
    private String title;
    private String description;
    private TaskPriority priority;
    private LocalDate deadline;
    private TaskStatus status;

    public Task(String title, String description, TaskPriority priority, LocalDate deadline, TaskStatus status) {
        this.id = tasksCount;
        tasksCount++;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.deadline = deadline;
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public String getDeadlineString() {
        LocalDate date = getDeadline();
        return date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
}