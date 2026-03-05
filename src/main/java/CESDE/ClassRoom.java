package CESDE;

public class ClassRoom {
    private int id;
    private String name;
    private int capacity;
    private boolean available;

    public ClassRoom(int id, String name, int capacity, boolean available) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.available = available;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ClassRoom{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                ", available=" + available +
                '}';
    }
}

