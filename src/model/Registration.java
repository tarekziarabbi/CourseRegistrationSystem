package model;

public class Registration {

    private String id;
    private String studentId;
    private String courseId;
    private long time;

    public Registration(String id, String studentId, String courseId, long time) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.time = time;
    }

    public String getStudentId() { return studentId; }
    public String getCourseId() { return courseId; }

    public String toFile() {
        return id + "|" + studentId + "|" + courseId + "|" + time;
    }

    public static Registration fromFile(String line) {
        String[] p = line.split("\\|");
        return new Registration(p[0], p[1], p[2], Long.parseLong(p[3]));
    }
}