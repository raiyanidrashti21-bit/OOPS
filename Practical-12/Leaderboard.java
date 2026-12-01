import java.util.*;

public class Leaderboard {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();

        scores.put("Rahul", 90);
        scores.put("Amit", 95);
        scores.put("Priya", 90);
        scores.put("Neha", 85);

        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(scores.entrySet());

        list.sort((a, b) -> {
            int result = b.getValue().compareTo(a.getValue());

            if (result == 0) {
                return a.getKey().compareTo(b.getKey());
            }

            return result;
        });

        System.out.println("Leaderboard:");

        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(
                    entry.getKey() + " - " + entry.getValue());
        }
    }
}