import java.util.*;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid name");
        }

        students.add(new Student(name));
    }

    public int getCount() {
        return students.size();
    }

    public void displayStudents() {
        for (Student s : students) {
            System.out.println(s.getName());
        }
    }
}