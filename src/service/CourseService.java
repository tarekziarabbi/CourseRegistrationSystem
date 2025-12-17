package service;

import model.Course;
import util.FileManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseService {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Course> courses = new ArrayList<>();

    public static void load() {
        courses.clear();
        for (String line : FileManager.read("courses.txt")) {
            try { courses.add(Course.fromFile(line)); }
            catch (Exception ignored) {}
        }
    }

    public static List<Course> getAll() { return courses; }

    public static void add() {
        try {
            System.out.print("Course ID: ");
            String id = sc.nextLine();

            for (Course c : courses)
                if (c.getId().equals(id)) {
                    System.out.println("Course already exists.");
                    return;
                }

            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Credit: ");
            int credit = Integer.parseInt(sc.nextLine());
            System.out.print("Capacity: ");
            int cap = Integer.parseInt(sc.nextLine());

            courses.add(new Course(id, name, credit, cap, 0));
            save();
            System.out.println("Course added.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }

    public static void view() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.printf("\n%-10s %-25s %-8s %-8s %-8s%n",
                "ID", "Name", "Credit", "Cap", "Enrolled");

        for (Course c : courses)
            System.out.printf("%-10s %-25s %-8d %-8d %-8d%n",
                    c.getId(), c.getName(), c.getCredit(),
                    c.getCapacity(), c.getEnrolled());
    }

    public static void save() {
        List<String> lines = new ArrayList<>();
        for (Course c : courses) lines.add(c.toFile());
        FileManager.write("courses.txt", lines);
    }
}