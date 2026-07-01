package com.abhinav.service;

import org.junit.Test;

public class TodoServiceTest {

    @Test
    public void testAddTask() {

        TodoService service = new TodoService();

        service.addTask("Learn Maven");

        System.out.println("Add task test executed successfully.");
    }

    @Test
    public void testViewTasks() {

        TodoService service = new TodoService();

        service.addTask("Task 1");
        service.addTask("Task 2");

        service.viewTasks();

        System.out.println("View tasks test executed successfully.");
    }

    @Test
    public void testRemoveTask() {

        TodoService service = new TodoService();

        service.addTask("Temporary Task");

        service.removeTask(0);

        System.out.println("Remove task test executed successfully.");
    }

    @Test
    public void testMarkCompleted() {

        TodoService service = new TodoService();

        service.addTask("Complete Maven");

        service.markCompleted(0);

        service.viewTasks();

        System.out.println("Mark completed test executed successfully.");
    }

    @Test
    public void testInvalidRemoveTask() {

        TodoService service = new TodoService();

        service.removeTask(100);

        System.out.println("Invalid remove test executed successfully.");
    }

    @Test
    public void testInvalidMarkCompleted() {

        TodoService service = new TodoService();

        service.markCompleted(50);

        System.out.println("Invalid mark completed test executed successfully.");
    }

    @Test
    public void testEmptyTaskView() {

        TodoService service = new TodoService();

        service.viewTasks();

        System.out.println("Empty task view test executed successfully.");
    }
}