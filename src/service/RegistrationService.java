package service;

import model.Course;
import model.Registration;
import model.Student;
import util.FileManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RegistrationService {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Registration> regs = new ArrayList<>();

    public static void load() {
        regs.clear();
        for (String line : FileManager.read("registrations.txt")) {
            try { regs.add(Registration.fromFile(line)); }
            catch (Exception ignored) {}
        }
    }

    public static void register(Student s) {
        CourseService.view();
        System.out.print("Course ID: ");
        String cid = sc.nextLine();

        for (Course c : CourseService.getAll()) {
            if (c.getId().equals(cid)) {

                if (!c.hasSeat()) {
                    System.out.println("No seat available.");
                    return;
                }

                if (s.getCurrentCredits() + c.getCredit() > s.getMaxCredits()) {
                    System.out.println("Credit limit exceeded.");
                    return;
                }

                c.enroll();
                s.addCredits(c.getCredit());
                regs.add(new Registration(
                        "R" + System.currentTimeMillis(),
                        s.getId(), cid, System.currentTimeMillis()
                ));

                saveAll();
                System.out.println("Course registered.");
                return;
            }
        }
        System.out.println("Course not found.");
    }

    public static void drop(Student s) {
        System.out.print("Course ID to drop: ");
        String cid = sc.nextLine();

        for (Registration r : regs) {
            if (r.getStudentId().equals(s.getId())
                    && r.getCourseId().equals(cid)) {

                for (Course c : CourseService.getAll())
                    if (c.getId().equals(cid)) {
                        c.drop();
                        s.reduceCredits(c.getCredit());
                    }

                regs.remove(r);
                saveAll();
                System.out.println("Course dropped.");
                return;
            }
        }
        System.out.println("You are not registered in this course.");
    }

    public static void viewMine(Student s) {
        boolean found = false;
        for (Registration r : regs) {
            if (r.getStudentId().equals(s.getId())) {
                System.out.println("- " + r.getCourseId());
                found = true;
            }
        }
        if (!found) System.out.println("No registrations found.");
    }

    private static void saveAll() {
        CourseService.save();

        List<String> lines = new ArrayList<>();
        for (Registration r : regs) lines.add(r.toFile());
        FileManager.write("registrations.txt", lines);

        StudentService.load();
    }
}