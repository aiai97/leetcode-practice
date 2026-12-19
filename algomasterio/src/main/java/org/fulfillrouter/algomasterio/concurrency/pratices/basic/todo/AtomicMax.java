package org.fulfillrouter.algomasterio.concurrency.pratices.basic.todo;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicMax {
    private final AtomicInteger value;

    public AtomicMax(int initialValue) {
        value = new AtomicInteger(initialValue);
    }

    public int updateAndGet(int candidate) {
        while (true) { // here
            int current = value.get();
            if (candidate <= current) {
                return current;
            }
            if (value.compareAndSet(current, candidate)) {
                return candidate;
            }
        }
    }

    public int get() {
        return value.get();
    }
}

class Main3 {
    public static void main(String[] args) throws InterruptedException {
        AtomicMax maximum = new AtomicMax(0);

        Thread first = new Thread(() -> {
            for (int candidate = 1; candidate <= 1000; candidate++) {
                maximum.updateAndGet(candidate);
            }
        });
        Thread second = new Thread(() -> {
            for (int candidate = 500; candidate <= 1499; candidate++) {
                maximum.updateAndGet(candidate);
            }
        });

        first.start();
        second.start();

        first.join();
        second.join();

        // The largest proposed candidate is 1499, so this always prints 1499.
        System.out.println(maximum.get());
    }
}