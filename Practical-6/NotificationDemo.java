@FunctionalInterface
interface Notifier {
    void send(String message);
}

interface Urgent {
}

class EmailNotifier implements Urgent {
}

class SMSNotifier {
}

public class NotificationDemo {
    public static void main(String[] args) {

        Notifier email = message ->
                System.out.println("Email: " + message);

        Notifier sms = message ->
                System.out.println("SMS: " + message);

        Notifier[] notifiers = {email, sms};

        for (Notifier n : notifiers) {
            n.send("Hello User");
        }

        // Urgent notification
        EmailNotifier urgentEmail = new EmailNotifier();

        if (urgentEmail instanceof Urgent) {
            email.send("URGENT: Meeting at 5 PM");
            email.send("URGENT: Reminder");
        }
    }
}