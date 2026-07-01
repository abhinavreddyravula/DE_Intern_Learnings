package com.abhinav.storage;

import com.abhinav.model.Todo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    private static final String FILE_NAME = "tasks.txt";

    public static void saveTasks(List<Todo> todos) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Todo todo : todos) {

                writer.write(todo.getTask() + "," + todo.isCompleted());
                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error saving tasks.");
        }
    }

    public static List<Todo> loadTasks() {

        List<Todo> todos = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return todos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                Todo todo = new Todo(parts[0]);

                if (Boolean.parseBoolean(parts[1])) {
                    todo.markCompleted();
                }

                todos.add(todo);
            }

        } catch (IOException e) {

            System.out.println("Error loading tasks.");
        }

        return todos;
    }
}