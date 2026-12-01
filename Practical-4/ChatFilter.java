
public class ChatFilter {
    String filter(String[] logs, String keyword) {
        StringBuilder report = new StringBuilder();
        int count = 0;

        for (String line : logs) {
            String[] parts = line.split(" ", 3);

            if (parts.length < 3) {
                continue;
            }

            String time = parts[0];
            String user = parts[1];
            String message = parts[2];

            if (message.toLowerCase().contains(keyword.toLowerCase())) {
                count++;
                report.append(time + " " + user + ": " + message + "\n");
            }
        }

        System.out.println("Matches: " + count);
        System.out.print(report);
        return report.toString();
    }
}