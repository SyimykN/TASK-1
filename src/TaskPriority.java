import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

public enum TaskPriority {
    LOW("Низкий ⬇️", 1),
    MEDIUM("Средний ↔️", 2),
    HIGH("Высокий ⬆️", 3);

    private final String translation;
    private final int intPriority;

    TaskPriority(String translation, int intPriority) {
        this.translation = translation;
        this.intPriority = intPriority;
    }

    public String getTranslation() {
        return translation;
    }

    public int getIntPriority() {
        return intPriority;
    }

    public static Optional<TaskPriority> getPriority(int intPriority) {
        return Arrays.stream(TaskPriority.values())
                .filter(taskPriority -> taskPriority.intPriority == intPriority)
                .findFirst();
    }

    public static String getIntPriorities() {
        return Arrays.stream(TaskPriority.values())
                .map(n -> String.valueOf(n.intPriority))
                .collect(Collectors.joining(", "));
    }
}
