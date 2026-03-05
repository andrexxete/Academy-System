package CESDE;

public class Registration {
    private int id;
    private Student student;
    private Course course;
    private  boolean active;

    public Registration(int id, Student student, Course course, boolean active) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.active = active;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return "Registration{" +
                "id=" + id +
                ", student=" + student.getName() +
                ", course=" + course.getName() +
                ", active=" + active +
                '}';
    }
}
