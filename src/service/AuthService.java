package service;

import model.Admin;
import model.Student;

import java.util.Scanner;

public class AuthService {

    private static final Scanner sc = new Scanner(System.in);

    public static void login() {

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        Admin admin = new Admin();
        if (email.equals(admin.getEmail()) && pass.equals(admin.getPassword())) {
            System.out.println("Admin login successful.");
            AdminMenu.show();
            return;
        }

        for (Student s : StudentService.getAll()) {
            if (s.getEmail().equals(email) && s.getPassword().equals(pass)) {
                System.out.println("Student login successful.");
                StudentMenu.show(s);
                return;
            }
        }

        System.out.println("Invalid email or password.");
    }
}