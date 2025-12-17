import service.*;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=== University Course Registration System ===");

        CourseService.load();
        StudentService.load();
        RegistrationService.load();

        while (true) {
            try {
                System.out.println("\n1. Login");
                System.out.println("2. Student Sign Up");
                System.out.println("0. Exit");
                System.out.print("Choose: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> AuthService.login();
                    case 2 -> StudentService.signUp();
                    case 0 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}