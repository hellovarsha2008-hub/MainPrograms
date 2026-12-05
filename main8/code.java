package record;


import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;

public class main8 {
    private static final Object printLock = new Object();
    private static final AtomicBoolean raceOver = new AtomicBoolean(false);

    static class Runner implements Runnable {
        private final String name;
        private final int minDelayMs;
        private final int maxDelayMs;

        public Runner(String name, int minDelayMs, int maxDelayMs) {
            this.name = name;
            this.minDelayMs = minDelayMs;
            this.maxDelayMs = maxDelayMs;
        }

        public void run() {
            for (int step = 1; step <= 10; step++) {
                try {
                    int delay = ThreadLocalRandom.current()
                            .nextInt(minDelayMs, maxDelayMs + 1);
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            synchronized (printLock) {
                System.out.println(name + " Finished!");

                if (raceOver.compareAndSet(false, true)) {
                    System.out.println();
                    System.out.println("======================================");
                    System.out.println(" WINNER: " + name + " finishes first!");
                    System.out.println("======================================");
                }
            }
        }
    }

    public static void main(String[] args) {
        raceOver.set(false);

        System.out.println("--- Race Starting! ---");

        Thread runnerA = new Thread(new Runner("Runner A", 100,100));
        Thread runnerB = new Thread(new Runner("Runner B", 100,100));

        runnerA.start();
        runnerB.start();

        try {
            runnerA.join();
            runnerB.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("--- Race Finished ---");
        System.out.println("==========================");
        System.out.println("NAME:VARSHA.S.S");
        System.out.println("REG.NO:2117250020494");
        System.out.println("==========================");
    }
}




