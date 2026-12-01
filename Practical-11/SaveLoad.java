
import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;
    transient String password;

    Student(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }
}

public class SaveLoad {
    public static void main(String[] args) throws Exception {
        Student[] s1 = {
            new Student(1, "Amit", "abc123"),
            new Student(2, "Riya", "xyz456")
        };

        ObjectOutputStream out =
            new ObjectOutputStream(new FileOutputStream("student.dat"));
        out.writeObject(s1);
        out.close();

        ObjectInputStream in =
            new ObjectInputStream(new FileInputStream("student.dat"));
        Student[] s2 = (Student[]) in.readObject();
        in.close();

        for (Student s : s2) {
            System.out.println(s.id + " " + s.name + " " + s.password);
        }
    }
}
