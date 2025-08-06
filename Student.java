public class Student {
    private int id;
    private String name;
    private String department;
    private int marks;

    public Student(int id, String name, String department, int marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getMarks() { return marks; }

    @Override
    public String toString() {
        return id + "," + name + "," + department + "," + marks;
    }

    public static Student fromCSV(String line) {
        String[] parts = line.split(",");
        return new Student(Integer.parseInt(parts[0]), parts[1], parts[2], Integer.parseInt(parts[3]));
    }
}
