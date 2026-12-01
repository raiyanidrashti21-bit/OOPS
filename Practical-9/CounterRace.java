class Counter {
    int count = 0;

    void increment() {
        count++;
    }

    synchronized void safeIncrement() {
        count++;
    }
}

public class CounterRace {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 100000; i++)
                c.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 100000; i++)
                c.increment();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Without synchronization: " + c.count);

        c.count = 0;

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 100000; i++)
                c.safeIncrement();
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 100000; i++)
                c.safeIncrement();
        });

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("With synchronization: " + c.count);
    }
}