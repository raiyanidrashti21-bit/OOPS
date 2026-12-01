import java.util.*;

public class UniqueVisitors {
    public static void main(String[] args) {

        String[] visitors = {
            "Amit", "Rahul", "Amit", "Priya", "Neha", "Rahul"
        };

        HashSet<String> set = new HashSet<>();
        LinkedHashSet<String> orderedSet = new LinkedHashSet<>();

        for (String name : visitors) {
            set.add(name);
            orderedSet.add(name);
        }

        System.out.println("Unique visitors: " + set.size());

        System.out.println("First three visitors:");

        int count = 0;

        for (String name : orderedSet) {
            if (count == 3) {
                break;
            }

            System.out.println(name);
            count++;
        }
    }
}