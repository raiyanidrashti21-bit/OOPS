
class SeatBooking {
    int seatsLeft = 5;
    int booked = 0;

    void book() {
        if (seatsLeft > 0) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            seatsLeft--;
            booked++;
            System.out.println(Thread.currentThread().getName()
                    + " booked a seat");
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " could not book a seat");
        }
    }

    synchronized void safeBook() {
        if (seatsLeft > 0) {
            seatsLeft--;
            booked++;
            System.out.println(Thread.currentThread().getName()
                    + " booked a seat");
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " could not book a seat");
        }
    }
}

public class SeatBookingRace {
    public static void main(String[] args) throws InterruptedException {
        SeatBooking s = new SeatBooking();
        Thread[] threads = new Thread[10];

        System.out.println("Without synchronization:");

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> s.book(), "Thread-" + (i + 1));
            threads[i].start();
        }

        for (int i = 0; i < 10; i++) {
            threads[i].join();
        }

        System.out.println("Seats left: " + s.seatsLeft);
        System.out.println("Seats booked: " + s.booked);

        s.seatsLeft = 5;
        s.booked = 0;

        System.out.println("\nWith synchronization:");

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> s.safeBook(), "Thread-" + (i + 1));
            threads[i].start();
        }

        for (int i = 0; i < 10; i++) {
            threads[i].join();
        }

        System.out.println("Seats left: " + s.seatsLeft);
        System.out.println("Seats booked: " + s.booked);
    }
}
