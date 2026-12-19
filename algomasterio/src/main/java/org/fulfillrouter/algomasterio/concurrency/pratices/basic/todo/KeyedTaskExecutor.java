package org.fulfillrouter.algomasterio.concurrency.pratices.basic.todo;

import java.util.concurrent.locks.ReentrantLock;

public class KeyedTaskExecutor {
    private final ReentrantLock[] locks;

    public KeyedTaskExecutor(int keyCount) {
        locks = new ReentrantLock[keyCount];
        for(int key = 0; key < keyCount; key++){
            locks[key] = new ReentrantLock();
        }
    }

    public void execute(int key, Runnable task) {
        ReentrantLock lock = locks[key];
        // task.run() executes the operation. Do not change or remove this line.
        lock.lock();
        try {
            task.run();
        } finally {
            lock.unlock();
        }

    }
}


class Main {
    public static void main(String[] args) throws InterruptedException {
        KeyedTaskExecutor executor = new KeyedTaskExecutor(3);
        int[] counts = new int[3];
        // every user -> 1500 times of execute() -> 3000 executions in total
        // competition between 2 users compete for the same place for 1500 times
        Runnable worker = () -> {
            for (int i = 0; i < 1500; i++) {
                int key = i % 3;
//                executor.execute(key, () -> counts[key]++);
                executor.execute(key, () -> {
                    counts[key]++;
                });
            }
        };

        Thread first = new Thread(worker);
        Thread second = new Thread(worker);

        first.start();
        second.start();

        first.join();
        second.join();

        // Each key's lock serializes the increments for that key, so no
        // update is lost and this always prints 3000.
        System.out.println(counts[0] + counts[1] + counts[2]);
    }
}
