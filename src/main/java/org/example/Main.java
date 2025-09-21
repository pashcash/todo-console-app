package org.example;

import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            TaskStorage taskStorage = new TaskStorage();

            Map<String, Task> tasks  = taskStorage.loadTasks();

            TaskManager taskManager = new TaskManager(tasks, taskStorage);

            taskManager.processManager();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}