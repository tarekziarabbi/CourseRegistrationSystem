package service;

import model.Student;
import util.FileManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentService {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();

    public static void load() {
        students.clear();
        for (String line : FileManager.read("students.txt")) {
            try { students.add(Student.fromFile(line)); }
            catch (Exception ignored) {}
        }
    }

    public static List<Student> getAll() { return students; }

    public static void signUp() {
        try {
            System.out.print("Student ID: ");
            String id = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();
            System.out.print("Department: ");
            String dept = sc.nextLine();
            System.out.print("Max Credits: ");
            int max = Integer.parseInt(sc.nextLine());

            students.add(new Student(id, name, email, pass, dept, max, 0));
            save();
            System.out.println("Student registered.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }

    public static void viewAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-10s %-20s %-10s %-10s%n",
                "ID", "Name", "Credits", "Max");

        for (Student s : students) {
            System.out.printf("%-10s %-20s %-10d %-10d%n",
                    s.getId(),
                    s.getName(),
                    s.getCurrentCredits(),
                    s.getMaxCredits());
        }

    }

    private static void save() {
        List<String> lines = new ArrayList<>();
        for (Student s : students) lines.add(s.toFile());
        FileManager.write("students.txt", lines);
    }
}