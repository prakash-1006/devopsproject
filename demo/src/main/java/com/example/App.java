package com.example;


import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numStudents;
        try {
            numStudents = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Exiting.");
            return;
        }

        for (int i = 1; i <= numStudents; i++) {
            System.out.print("Enter name of student " + i + ": ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                System.out.println("Hello " + name + ", welcome to the class!");
            } else {
                System.out.println("Empty name skipped.");
            }
        }
        scanner.close();
        System.out.println("Greeting session complete.");
    }
}
