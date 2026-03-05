package CESDE;

public class Course {
    private int id;
    private String name;
    private Teacher teacher;
    private ClassRoom classRoom;
    // constructor


    public Course(int id, String name, Teacher teacher, ClassRoom classRoom, School school1) {
        this.id = id;
        this.name = name;
        this.teacher = teacher;
        this.classRoom = classRoom;
    }

    public String getName() {
        return name;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public ClassRoom getClassRoom() {
        return classRoom;
    }
    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", teacher=" + teacher.getName() +
                ", classRoom=" + classRoom.getName() +
                '}';
    }
}

