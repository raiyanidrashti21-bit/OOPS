import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Run {
}

class MyTests {

    @Run
    public void testOne() {
        System.out.println("Test One Passed");
    }

    @Run
    public void testTwo() {
        System.out.println("Test Two Passed");
    }

    public void normalMethod() {
        System.out.println("Not a test");
    }
}

public class MiniTestRunner {
    public static void main(String[] args) throws Exception {

        MyTests obj = new MyTests();

        Method[] methods = MyTests.class.getDeclaredMethods();

        int count = 0;

        for (Method m : methods) {
            if (m.isAnnotationPresent(Run.class)) {
                m.invoke(obj);
                count++;
            }
        }

        System.out.println("Total tests: " + count);
    }
}