interface Switchable {
    void on();
    void off();

    default void toggle() {
        System.out.println("Device toggled");
    }
}

class Fan implements Switchable {
    public void on() {
        System.out.println("Fan is ON");
    }

    public void off() {
        System.out.println("Fan is OFF");
    }
}

class Light implements Switchable {
    public void on() {
        System.out.println("Light is ON");
    }

    public void off() {
        System.out.println("Light is OFF");
    }
}

@FunctionalInterface
interface CanSwitchOn {
    boolean check(int hour);
}

public class RemoteControl {
    public static void main(String[] args) {

        Switchable[] devices = {new Fan(), new Light()};

        for (Switchable device : devices) {
            device.on();
            device.toggle();
            device.off();
        }

        // Anonymous class
        CanSwitchOn rule1 = new CanSwitchOn() {
            public boolean check(int hour) {
                return hour >= 6 && hour <= 22;
            }
        };

        // Lambda expression
        CanSwitchOn rule2 =
                hour -> hour >= 6 && hour <= 22;

        System.out.println("Anonymous: " + rule1.check(10));
        System.out.println("Lambda: " + rule2.check(23));
    }
}