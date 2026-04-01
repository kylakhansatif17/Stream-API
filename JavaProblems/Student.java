package JavaProblems;

public class Student {
    private int id;
    private String name;

    // Constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // toString (biar bisa ditampilkan)
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}