import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotBlank {
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface MaxLength {
    int value();
}

class Student {
    @NotBlank
    String name = "";

    @MaxLength(10)
    String city = "Ahmedabad";
}

public class FormValidator {
    public static void main(String[] args) throws Exception {

        Student s = new Student();

        Field[] fields = Student.class.getDeclaredFields();

        for (Field f : fields) {
            f.setAccessible(true);
            String value = (String) f.get(s);

            if (f.isAnnotationPresent(NotBlank.class)
                    && value.trim().isEmpty()) {
                System.out.println(f.getName() + " cannot be blank");
            }

            if (f.isAnnotationPresent(MaxLength.class)) {
                MaxLength m = f.getAnnotation(MaxLength.class);

                if (value.length() > m.value()) {
                    System.out.println(f.getName() + " is too long");
                }
            }
        }
    }
}