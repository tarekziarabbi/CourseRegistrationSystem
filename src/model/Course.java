package model;

public class Course {

    private String id;
    private String name;
    private int credit;
    private int capacity;
    private int enrolled;

    public Course(String id, String name, int credit, int capacity, int enrolled) {
        this.id = id;
        this.name = name;
        this.credit = credit;
        this.capacity = capacity;
        this.enrolled = enrolled;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getCredit() { return credit; }
    public int getCapacity() { return capacity; }
    public int getEnrolled() { return enrolled; }

    public boolean hasSeat() {
        return enrolled < capacity;
    }

    public void enroll() { enrolled++; }
    public void drop() { enrolled--; }

    public String toFile() {
        return id + "|" + name + "|" + credit + "|" + capacity + "|" + enrolled;
    }

    public static Course fromFile(String line) {
        String[] p = line.split("\\|");
        return new Course(
                p[0], p[1],
                Integer.parseInt(p[2]),
                Integer.parseInt(p[3]),
                Integer.parseInt(p[4])
        );
    }
}