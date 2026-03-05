package CESDE;

public class Teacher {
    private int id;
    private String name;
    private String email;

    public Teacher() {
    }

    public Teacher(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }
    @Override
    public String toString(){
        return "Teacher{" +
                "id" + id +
                ", name = " + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
