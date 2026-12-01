import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Column {
    String name();
}

class Employee {
    @Column(name = "employee_name")
    String name;

    @Column(name = "employee_age")
    int age;
}

public class ColumnDemo {
    public static void main(String[] args) throws Exception {

        String[] headers = {"employee_name", "employee_age"};
        String[] data = {"Rahul", "21"};

        Employee e = new Employee();

        Field[] fields = Employee.class.getDeclaredFields();

        for (Field f : fields) {
            Column c = f.getAnnotation(Column.class);

            for (int i = 0; i < headers.length; i++) {

                if (headers[i].equals(c.name())) {
                    f.setAccessible(true);

                    if (f.getType() == String.class) {
                        f.set(e, data[i]);
                    } else if (f.getType() == int.class) {
                        f.set(e, Integer.parseInt(data[i]));
                    }
                }
            }
        }

        System.out.println("Name: " + e.name);
        System.out.println("Age: " + e.age);
    }
}