package org.fulfillrouter.algomasterio.concurrency.pratices.basic.middle;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class TimedLock {
    private final ReentrantLock lock;

    public TimedLock() {
        lock = new ReentrantLock();
    }

    public boolean tryRun(Runnable task, int timeoutMillis) throws InterruptedException {
        if (lock.tryLock(timeoutMillis, TimeUnit.MILLISECONDS)) {
            try {
                task.run();
                return true;
            } finally {
                lock.unlock();
            }
        } else {
            return false;
        }
    }
}

class Main2 {
    public static void main(String[] args) throws InterruptedException {
        TimedLock lock = new TimedLock();
        int[] counter = new int[1];

        Runnable worker = () -> {
            try {
                for (int i = 0; i < 1000; i++) {
                    lock.tryRun(() -> counter[0]++, 5000);
                }
            } catch (InterruptedException error) {
                Thread.currentThread().interrupt();
            }
        };

        Thread first = new Thread(worker);
        Thread second = new Thread(worker);

        first.start();
        second.start();

        first.join();
        second.join();

        // The critical sections are short, so every acquisition succeeds
        // well before the timeout and this always prints 2000.
        System.out.println(counter[0]);
    }
}