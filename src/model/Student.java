package model;

public class Student extends User {

    private String department;
    private int maxCredits;
    private int currentCredits;

    public Student(String id, String name, String email, String password,
                   String department, int maxCredits, int currentCredits) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.department = department;
        this.maxCredits = maxCredits;
        this.currentCredits = currentCredits;
    }

    public String getId() { return id; }
    public int getMaxCredits() { return maxCredits; }
    public int getCurrentCredits() { return currentCredits; }

    public void addCredits(int c) { currentCredits += c; }
    public void reduceCredits(int c) { currentCredits -= c; }

    public String toFile() {
        return id + "|" + name + "|" + email + "|" + password + "|" +
                department + "|" + maxCredits + "|" + currentCredits;
    }

    public static Student fromFile(String line) {
        String[] p = line.split("\\|");
        return new Student(
                p[0], p[1], p[2], p[3],
                p[4], Integer.parseInt(p[5]), Integer.parseInt(p[6])
        );
    }
}