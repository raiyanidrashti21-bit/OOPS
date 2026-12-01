import java.util.*;

interface Discount {
    double apply(double price);
}

public class DiscountEngine {
    public static void main(String[] args) {

        List<Double> prices = Arrays.asList(1000.0, 2000.0, 3000.0);

        Discount festival = price -> price * 0.80;
        Discount student = price -> price * 0.90;

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Festival Discount");
        System.out.println("2. Student Discount");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        Discount selected;

        if (choice == 1) {
            selected = festival;
        } else {
            selected = student;
        }

        for (double price : prices) {
            System.out.println("Original: " + price);
            System.out.println("Final: " + selected.apply(price));
        }

        sc.close();
    }
}s