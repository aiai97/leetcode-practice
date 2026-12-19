package org.fulfillrouter.algomasterio.concurrency.pratices.basic.todo.concurrencypatterns;

public class Promise {
    private final Object lock = new Object();
    private boolean done = false;
    private int value;

    public Promise() {
    }

    public boolean complete(int value) {
        synchronized (lock) {
            if (done) {
                return false;
            }
            this.value = value;
            done = true;
            lock.notifyAll();
            return true;
        }
    }

    public int get() throws InterruptedException {
        synchronized (lock) {
            while (!done) {
                lock.wait();
            }
            return value;
        }
    }

    public boolean isDone() {
        synchronized (lock) {
            return done;
        }
    }
}


class Main {
    public static void main(String[] args) throws InterruptedException {
        // 3 users -> wait for the results
        Promise promise = new Promise();
        int[] seen = new int[3];

        Thread[] consumers = new Thread[3];
        for (int index = 0; index < 3; index++) {
            final int slot = index;
            consumers[slot] = new Thread(() -> {
                try {
                    seen[slot] = promise.get();
                } catch (InterruptedException ignored) {
                }
            });
            consumers[slot].start();
        }

        promise.complete(7);

        for (Thread consumer : consumers) {
            consumer.join();
        }

        // Every consumer receives the single completed value 7, so this
        // always prints 21.
        System.out.println(seen[0] + seen[1] + seen[2]);
    }
}