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

    public static TaskPriority getPriority(int intPriority) {
        for (TaskPriority priority: TaskPriority.values()) {
            if (priority.intPriority == intPriority) {
                return priority;
            }
        }
        return null;
    }

    public static String getIntPriorities() {
        StringBuilder sb = new StringBuilder();
        for (TaskPriority priority : TaskPriority.values()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(priority.intPriority);
        }
        return sb.toString();
    }
}
