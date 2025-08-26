package com.miempresa.todolist;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(String text) {
        if (text != null && !text.trim().isEmpty()) {
            Task newTask = new Task(text.trim());
            tasks.add(newTask);
        }
    }

    public boolean removeTask(long taskId) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == taskId) {
                tasks.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean toggleTask(long taskId) {
        for (Task task : tasks) {
            if (task.getId() == taskId) {
                task.toggleCompleted();
                return true;
            }
        }
        return false;
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public int getCompletedTaskCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }
        return count;
    }
}
