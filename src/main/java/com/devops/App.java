package com.devops;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class App {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        student student = new student();

        while (true) {
            System.out.println("\n====== STUDENT MENU ======");
            System.out.println("1. Enter Student Info");
            System.out.println("2. Show Result");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String input = br.readLine();

            if (input == null) {
                System.out.println("No input detected. Exiting...");
                break;
            }

            int choice = Integer.parseInt(input);

            if (choice == 1) {
                System.out.print("Enter Student ID: ");
                int id = Integer.parseInt(br.readLine());

                System.out.print("Enter Student Name: ");
                String name = br.readLine();

                System.out.print("Enter Student Marks: ");
                int marks = Integer.parseInt(br.readLine());

                student.setStudent(id, name, marks);
                System.out.println("Student data saved!");

            } else if (choice == 2) {
                student.showResult();

            } else if (choice == 3) {
                System.out.println("Exiting application...");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
