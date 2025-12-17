package service;

import model.Student;

import java.util.Scanner;

public class StudentMenu {

    private static final Scanner sc = new Scanner(System.in);

    public static void show(Student s) {

        while (true) {
            try {
                System.out.println("\n--- Student Menu ---");
                System.out.println("1. View Courses");
                System.out.println("2. Register Course");
                System.out.println("3. Drop Course");
                System.out.println("4. My Courses");
                System.out.println("0. Logout");
                System.out.print("Choose: ");

                int ch = Integer.parseInt(sc.nextLine());

                switch (ch) {
                    case 1 -> CourseService.view();
                    case 2 -> RegistrationService.register(s);
                    case 3 -> RegistrationService.drop(s);
                    case 4 -> RegistrationService.viewMine(s);
                    case 0 -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a number only.");
            }
        }
    }
}