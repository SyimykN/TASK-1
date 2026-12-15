import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

public enum TaskStatus {
    NOT_STARTED("Не начато ❌", 1),
    IN_PROGRESS("В процессе ⏳", 2),
    DONE("Сделано ✅", 3);

    private final String description;
    private final int intStatus;

    TaskStatus(String description, int intStatus) {
        this.description = description;
        this.intStatus = intStatus;
    }

    public String getDescription() {
        return description;
    }

    public int getIntStatus() {
        return intStatus;
    }

    public static Optional<TaskStatus> getStatus(int intStatus) {
        return Arrays.stream(TaskStatus.values())
                .filter(taskStatus -> taskStatus.intStatus == intStatus)
                .findFirst();
    }

    public static String getIntStatuses() {
        return Arrays.stream(TaskStatus.values())
                .map(n -> String.valueOf(n.intStatus))
                .collect(Collectors.joining(", "));
    }
}
