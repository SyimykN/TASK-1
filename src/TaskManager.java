import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class TaskManager {
    private final TaskHandler taskHandler;
    private final Scanner scanner;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public TaskManager() {
        taskHandler = new TaskHandler();
        scanner = new Scanner(System.in);
    }

    public void start() {
        int menuInput = 0;
        while (menuInput != 5) {
            TaskPrinter.printMenu();
            checkIfInt();
            menuInput = scanner.nextInt();
            scanner.nextLine();
            switch (menuInput) {
                case 1 -> handleAddTask();
                case 2 -> handleShowAllTasks();
                case 3 -> handleDeleteTask();
                case 4 -> handleStatusUpdate();
                case 5 -> {
                    TaskPrinter.printBye();
                }
                default -> TaskPrinter.printNoSuchMenu();
            }
        }
    }

    private void handleAddTask() {
        if (!taskHandler.isEnoughPlace()) {
            TaskPrinter.printTasksListIsFull();
            return;
        }

        String title = askForTaskTitle();
        String description = askForTaskDescription();
        TaskPriority priority = TaskPriority.getPriority(askForTaskPriority());
        LocalDate deadline = askForTaskDeadline();
        TaskStatus status = TaskStatus.NOT_STARTED;
        Task task = new Task(title, description, priority, deadline, status);

        if (!taskHandler.addTask(task)) {
            TaskPrinter.printTasksListIsFull();
            return;
        }
        TaskPrinter.printTaskAdded();
    }

    private void handleShowAllTasks() {
        if (taskHandler.isNoTasks()) {
            TaskPrinter.printNoTasks();
            return;
        }

        TaskPrinter.printAllTasks(taskHandler.getTasks());
    }

    private void handleDeleteTask() {
        if (taskHandler.isNoTasks()) {
            TaskPrinter.printNoTasks();
            return;
        }

        TaskPrinter.printEnterTaskIdToDelete();
        checkIfInt();
        int id = scanner.nextInt();
        Task taskToDelete = taskHandler.getTaskById(id);

        if (taskToDelete == null) {
            TaskPrinter.printNoSuchTask();
            return;
        }
        TaskPrinter.printTaskDeleted(taskToDelete);
        taskHandler.deleteTask(taskToDelete);
    }

    private void handleStatusUpdate() {
        if (taskHandler.isNoTasks()) {
            TaskPrinter.printNoTasks();
            return;
        }

        TaskPrinter.printEnterTaskIdToComplete();
        checkIfInt();
        int id = scanner.nextInt();
        Task taskToUpdate = taskHandler.getTaskById(id);

        if (taskToUpdate == null) {
            TaskPrinter.printNoSuchTask();
            return;
        }

        TaskPrinter.printChooseTaskStatus();
        checkIfInt();
        int taskStatus = scanner.nextInt();
        while (TaskStatus.getStatus(taskStatus) == null) {
            TaskPrinter.printIncorrectTaskStatus();
            TaskPrinter.printChooseTaskStatus();
            checkIfInt();
            taskStatus = scanner.nextInt();
        }

        taskToUpdate.setStatus(TaskStatus.getStatus(taskStatus));
        TaskPrinter.printTaskStatusUpdated(taskToUpdate);
    }

    private String askForTaskTitle() {
        TaskPrinter.printEnterTaskTitle();
        String title = scanner.nextLine();
        while (title.isBlank()) {
            TaskPrinter.printTitleCantBeEmpty();
            TaskPrinter.printEnterTaskTitle();
            title = scanner.nextLine();
        }
        return title;
    }

    private String askForTaskDescription() {
        TaskPrinter.printEnterTaskDescription();
        return scanner.nextLine();
    }

    private int askForTaskPriority() {
        TaskPrinter.printChooseTaskPriority();
        checkIfInt();
        int taskPriority = scanner.nextInt();
        while (TaskPriority.getPriority(taskPriority) == null) {
            TaskPrinter.printIncorrectTaskPriority();
            TaskPrinter.printChooseTaskPriority();
            checkIfInt();
            taskPriority = scanner.nextInt();
        }
        return taskPriority;
    }

    private LocalDate askForTaskDeadline() {
        scanner.nextLine();
        while (true) {
            try {
                TaskPrinter.printEnterTaskDeadline();
                String stringDate = scanner.nextLine();
                LocalDate date = LocalDate.parse(stringDate, formatter);
                if (date.isBefore(LocalDate.now())) {
                    TaskPrinter.printPastForDeadline();
                    continue;
                }
                return date;
            } catch (DateTimeParseException e) {
                TaskPrinter.printIncorrectFormatForDeadline();
            }
        }
    }

    private void checkIfInt() {
        while (!scanner.hasNextInt()) {
            TaskPrinter.printEnterNumber();
            scanner.next();
        }
    }
}