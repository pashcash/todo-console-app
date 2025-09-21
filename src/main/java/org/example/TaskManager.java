package org.example;

import org.example.enums.TaskManagerAction;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class TaskManager {
    private Map<String, Task> tasks;
    private TaskStorage taskStorage;
    private Scanner scanner;

    public TaskManager(Map<String, Task> tasks, TaskStorage taskStorage) {
        this.tasks = tasks;
        this.taskStorage = taskStorage;
        this.scanner = new Scanner(System.in);
    }

    public void processManager() throws Exception {
        System.out.println("Choose next action: ");

        TaskManagerAction [] managerActions = TaskManagerAction.values();

        Arrays.stream(managerActions)
            .forEach(System.out::println);

        String action = scanner.nextLine();

        TaskManagerAction taskManagerAction = Arrays.stream(managerActions)
            .filter(managerAction -> action.equals(managerAction.getId()))
            .findFirst()
            .orElse(null);

        if (TaskManagerAction.LEAVE_TASK_MANAGER.equals(taskManagerAction)) {
            scanner.close();
            taskStorage.saveTasks(this.tasks);
            return;
        } else if (taskManagerAction != null) {
            processAction(taskManagerAction);
        } else {
            System.out.println("Invalid action, please try again");
        }

        processManager();
    }

    private void processAction(TaskManagerAction action) {
        switch (action) {
            case ADD_TASK:
                addTask();
                break;
            case DELETE_TASK:
                deleteTask();
                break;
            case MARK_TASK_AS_DONE:
                markTaskAsDone();
                break;
            case SHOW_TASKS:
                showAllTasks();
                break;
            case SHOW_ACTIVE_TASKS:
                showTasks(false);
                break;
            case SHOW_DONE_TASKS:
                showTasks(true);
                break;
        }
    }

    private void addTask() {
        try {
            System.out.println("Enter task name:");
            String taskName = scanner.nextLine();

            System.out.println("Enter task description:");
            String taskDescription = scanner.nextLine();

            System.out.println("Enter due date:");
            LocalDate dueDate = LocalDate.parse(scanner.nextLine());

            Task task = new Task(taskName, taskDescription, dueDate, false);

            this.tasks.put(UUID.randomUUID().toString(), task);

            System.out.println("Task added successfully");
        } catch (Exception e) {
            System.out.println("Invalid parameters, please try again");
        }
    }

    private void deleteTask() {
        try {
            System.out.println("Enter task ident to delete:");
            String taskIdent = scanner.nextLine();

            this.tasks.remove(taskIdent);

            System.out.println("Task added successfully");
        } catch (Exception e) {
            System.out.println("Invalid parameters, please try again");
        }
    }

    private void markTaskAsDone() {
        try {
            System.out.println("Enter task ident to update:");
            String taskIdent = scanner.nextLine();

            Task task = this.tasks.get(taskIdent);
            task.setCompleted(true);
            this.tasks.put(taskIdent, task);

            System.out.println("Task updated successfully");
        } catch (Exception e) {
            System.out.println("Invalid parameters, please try again");
        }
    }

    private void showAllTasks( ) {
        this.tasks.forEach((key, value) ->
            System.out.println("UUID: " + key + " " + value)
        );
    }

    private void showTasks(Boolean completed) {
        this.tasks.forEach((key, task) -> {
            if (task != null && completed.equals(task.getCompleted())) {
                System.out.println("UUID: " + key + " " + task);
            }
        });
    }
}
