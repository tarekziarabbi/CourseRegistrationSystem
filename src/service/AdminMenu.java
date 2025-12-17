package service;

import java.util.Scanner;

public class AdminMenu {

    private static final Scanner sc = new Scanner(System.in);

    public static void show() {

        while (true) {
            try {
                System.out.println("\n--- Admin Menu ---");
                System.out.println("1. Add Course");
                System.out.println("2. View Courses");
                System.out.println("3. View All Students");
                System.out.println("0. Logout");
                System.out.print("Choose: ");

                int ch = Integer.parseInt(sc.nextLine());

                switch (ch) {
                    case 1 -> CourseService.add();
                    case 2 -> CourseService.view();
                    case 3 -> StudentService.viewAllStudents();
                    case 0 -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a number only.");
            }
        }
    }
}