package com.abhinav.ui;

import com.abhinav.service.TodoService;

import java.util.Scanner;

import org.apache.commons.lang3.StringUtils;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TodoService service = new TodoService();
        System.out.println(StringUtils.capitalize("maven learning"));

        while (true) {

            System.out.println("\n===== TODO MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Mark Task Completed");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter task: ");
                    String task = scanner.nextLine();

                    service.addTask(task);
                    break;

                case 2:

                    service.viewTasks();
                    break;

                case 3:

                    System.out.print("Enter task number to remove: ");
                    int removeIndex = scanner.nextInt();

                    service.removeTask(removeIndex - 1);
                    break;

                case 4:

                    System.out.print("Enter task number to mark completed: ");
                    int completeIndex = scanner.nextInt();

                    service.markCompleted(completeIndex - 1);
                    break;

                case 5:

                    System.out.println("Exiting application...");
                    return;

                default:

                    System.out.println("Invalid choice.");
                
            
            }
        }
    }
}