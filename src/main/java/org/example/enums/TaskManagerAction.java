package org.example.enums;

public enum TaskManagerAction {
    ADD_TASK("1", "Add task"),
    DELETE_TASK("2", "Delete task"),
    MARK_TASK_AS_DONE("3", "Mark task as done"),
    SHOW_TASKS("4", "Show all tasks"),
    SHOW_ACTIVE_TASKS("5", "Show active tasks"),
    SHOW_DONE_TASKS("6", "Show done tasks"),
    LEAVE_TASK_MANAGER("0", "Leave task manager");

    private String id;
    private String description;

    TaskManagerAction(String id, String description) {
        this.id = id;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + "." + description;
    }
}
