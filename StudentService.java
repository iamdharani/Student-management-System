import java.io.*;
import java.util.*;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.csv";

    public StudentService() {
        loadStudents();
    }

    public void addStudent(Student student) {
        students.add(student);
        saveStudents();
    }

    public void viewStudents() {
        for (Student s : students) {
            System.out.println(s.getId() + " - " + s.getName() + " - " + s.getDepartment() + " - " + s.getMarks());
        }
    }

    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public boolean deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) saveStudents();
        return removed;
    }

    private void loadStudents() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                students.add(Student.fromCSV(line));
            }
        } catch (IOException e) {
            // File might not exist yet
        }
    }

    private void saveStudents() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
