import java.util.Arrays;
import java.util.List;

public final class TaskPrinter {
    private TaskPrinter() {
        throw new UnsupportedOperationException();
    }

    public static void printMenu() {
        System.out.println("Меню:");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Удалить задачу");
        System.out.println("4. Обновить статус задачи");
        System.out.println("5. Выход\n");
        System.out.println("Выберите пункт меню:");
    }

    public static void printBye() {
        System.out.println("До новых встреч!");
    }

    public static void printNoSuchMenu() {
        System.out.println("Такого пункта меню не существует!");
    }

    public static void printTasksListIsFull() {
        System.out.println("Список задач переполнен!");
    }

    public static void printEnterTaskTitle() {
        System.out.println("Введите название задачи:");
    }

    public static void printEnterTaskDescription() {
        System.out.println("Введите описание задачи:");
    }

    public static void printChooseTaskPriority() {
        System.out.println("Выберите приоритет задачи (соответствующей цифрой): ");
        Arrays.stream(TaskPriority.values()).forEach(taskPriority -> {
            System.out.println(taskPriority.getIntPriority() + " - " + taskPriority.getTranslation());
        });
    }

    public static void printEnterTaskDeadline() {
        System.out.println("Введите крайний срок для задачи в формате 31.12.2026:");
    }

    public static void printTaskAdded() {
        System.out.println("Задача добавлена!");
    }

    public static void printNoTasks() {
        System.out.println("Ваш список задач пуст!");
    }

    public static void printEnterTaskIdToDelete() {
        System.out.println("Введите id задачи для удаления: ");
    }

    public static void printNoSuchTask() {
        System.out.println("Задача с таким id не существует!");
    }

    public static void printTaskDeleted() {
        System.out.println("Задача удалена!");
    }

    public static void printEnterTaskIdToChangeStatus() {
        System.out.println("Введите id задачи чтобы поменять статус:");
    }

    public static void printChooseTaskStatus() {
        System.out.println("Выберите cтатус задачи (соответствующей цифрой): ");
        Arrays.stream(TaskStatus.values()).forEach(taskStatus -> {
            System.out.println(taskStatus.getIntStatus() + " - " + taskStatus.getDescription());
        });
    }

    public static void printEnterNumber() {
        System.out.println("Введите цифру!");
    }

    public static void printTitleCantBeEmpty() {
        System.out.println("Название не может быть пустым!");
    }

    public static void printIncorrectTaskPriority() {
        System.out.println("Вы ввели неправильный приоритет задачи, вводите только: " + TaskPriority.getIntPriorities());
    }

    public static void printIncorrectFormatForDeadline() {
        System.out.println("Неправильный формат даты!");
    }

    public static void printPastForDeadline() {
        System.out.println("Дедлайн не может быть в прошлом!");
    }

    public static void printAllTasks(List<Task> tasks) {
        System.out.println("Список задач:");
        tasks.forEach(task -> {
            System.out.println("---------------------------");
            System.out.println("id задачи: " + task.getId());
            System.out.println("Название задачи: " + task.getTitle());
            System.out.println("Описание задачи: " + task.getDescription());
            System.out.println("Статус задачи: " + task.getStatus().getDescription().toLowerCase());
            System.out.println("Приоритет задачи: " + task.getPriority().getTranslation().toLowerCase());
            System.out.println("Дедлайн задачи: " + task.getDeadlineString() + " 🔥");
            System.out.println();
        });
    }

    public static void printTaskStatusUpdated() {
        System.out.println("Статус задачи обновлен!");
    }

    public static void printIncorrectTaskStatus() {
        System.out.println("Вы ввели неправильный статус задачи, вводите только: " + TaskStatus.getIntStatuses());
    }
}
