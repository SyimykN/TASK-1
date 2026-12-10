import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.Scanner;

public class TaskManager {
    private final TaskHandler taskHandler;
    private final Scanner scanner;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public TaskManager() {
        taskHandler = new TaskHandlerImpl();
        scanner = new Scanner(System.in);
    }

    // region: Start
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
    //endregion

    // region: Handling task
    private void handleAddTask() {
        if (!taskHandler.isEnoughPlace()) {
            TaskPrinter.printTasksListIsFull();
            return;
        }

        String title = askForTaskTitle();
        String description = askForTaskDescription();
        Optional<TaskPriority> priority = TaskPriority.getPriority(askForTaskPriority());
        LocalDate deadline = askForTaskDeadline();
        TaskStatus status = TaskStatus.NOT_STARTED;
        Task task = new Task(title, description, priority.get(), deadline, status);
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
        boolean taskDeleted = taskHandler.deleteTask(id);
        if (taskDeleted) {
            TaskPrinter.printTaskDeleted();
        } else {
            TaskPrinter.printNoSuchTask();
        }
    }

    private void handleStatusUpdate() {
        if (taskHandler.isNoTasks()) {
            TaskPrinter.printNoTasks();
            return;
        }
        TaskPrinter.printEnterTaskIdToChangeStatus();
        checkIfInt();
        int id = scanner.nextInt();
        if (!taskHandler.isTaskPresent(id)) {
            TaskPrinter.printNoSuchTask();
            return;
        }
        TaskPrinter.printChooseTaskStatus();
        checkIfInt();
        int taskStatusInt = scanner.nextInt();
        while (TaskStatus.getStatus(taskStatusInt).isEmpty()) {
            TaskPrinter.printIncorrectTaskStatus();
            TaskPrinter.printChooseTaskStatus();
            checkIfInt();
            taskStatusInt = scanner.nextInt();
        }

        Optional<TaskStatus> newStatus = TaskStatus.getStatus(taskStatusInt);
        newStatus.ifPresentOrElse((taskStatus) -> {
            if (taskHandler.updateStatus(id, taskStatus)) {
                TaskPrinter.printTaskStatusUpdated();
            } else {
                TaskPrinter.printNoSuchTask();
            }
        }, TaskPrinter::printIncorrectTaskStatus);
    }
    //endregion

    //region: Asking for user input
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
        while (TaskPriority.getPriority(taskPriority).isEmpty()) {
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
    //endregion

    private void checkIfInt() {
        while (!scanner.hasNextInt()) {
            TaskPrinter.printEnterNumber();
            scanner.next();
        }
    }
}