package com.abhinav.service;

import com.abhinav.model.Todo;
import com.abhinav.storage.FileStorage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class TodoService {

    private static final Logger logger =
            LoggerFactory.getLogger(TodoService.class);

    private List<Todo> todos;

    public TodoService() {

        logger.info("Loading tasks from file.");

        todos = FileStorage.loadTasks();

        logger.info("Tasks loaded successfully.");
    }

    public void addTask(String task) {

        todos.add(new Todo(task));

        FileStorage.saveTasks(todos);

        logger.info("Task added successfully: {}", task);
    }

    public void viewTasks() {

        if (todos.isEmpty()) {

            logger.warn("No tasks available.");

            return;
        }

        logger.info("Displaying all tasks.");

        for (int i = 0; i < todos.size(); i++) {

            System.out.println((i + 1) + ". " + todos.get(i));
        }
    }

    public void removeTask(int index) {

        if (index >= 0 && index < todos.size()) {

            String removedTask = todos.get(index).getTask();

            todos.remove(index);

            FileStorage.saveTasks(todos);

            logger.info("Task removed successfully: {}", removedTask);

        } else {

            logger.warn("Invalid task number entered for removal.");
        }
    }

    public void markCompleted(int index) {

        if (index >= 0 && index < todos.size()) {

            todos.get(index).markCompleted();

            FileStorage.saveTasks(todos);

            logger.info("Task marked completed: {}",
                    todos.get(index).getTask());

        } else {

            logger.warn("Invalid task number entered for completion.");
        }
    }
}