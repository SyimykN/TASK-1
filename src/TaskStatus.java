public enum TaskStatus {
    NOT_STARTED("Не начато ❌", 1),
    IN_PROGRESS("В процессе ⏳", 2),
    DONE("Cделано ✅", 3);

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

    public static TaskStatus getStatus(int intStatus) {
        for (TaskStatus status: TaskStatus.values()) {
            if (status.intStatus == intStatus) {
                return status;
            }
        }
        return null;
    }

    public static String getIntStatuses() {
        StringBuilder sb = new StringBuilder();
        for (TaskStatus status : TaskStatus.values()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(status.intStatus);
        }
        return sb.toString();
    }
}
