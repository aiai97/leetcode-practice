package org.fulfillrouter.algomasterio.concurrency.pratices.basic.todo;

import java.util.concurrent.locks.ReentrantLock;

public class TwoKeyTaskExecutor {
    private final ReentrantLock[] locks;

    public TwoKeyTaskExecutor(int keyCount) {
        locks = new ReentrantLock[keyCount];
        for (int key = 0; key < keyCount; key++) {
            locks[key] = new ReentrantLock();
        }
    }

    public void execute(int firstKey, int secondKey, Runnable task) {
        if (firstKey == secondKey) {
            ReentrantLock lock = locks[firstKey];
            lock.lock();
            try {
                task.run();
            } finally {
                lock.unlock();
            }
            return;
        }

        int lowerKey = Math.min(firstKey, secondKey);
        int higherKey = Math.max(firstKey, secondKey);
        locks[lowerKey].lock();
        locks[higherKey].lock();
        try {
            task.run();
        } finally {
            locks[higherKey].unlock();
            locks[lowerKey].unlock();
        }
    }
}


class Main5 {
    public static void main(String[] args) throws InterruptedException {
        TwoKeyTaskExecutor executor = new TwoKeyTaskExecutor(4);
        int[] counter = {0};

        Thread first = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                executor.execute(1, 2, () -> counter[0]++);
            }
        });
        Thread second = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                executor.execute(2, 1, () -> counter[0]++);
            }
        });

        first.start();
        second.start();

        first.join();
        second.join();

        // Both pairs lock key 1 before key 2, so the increments serialize
        // without deadlock and this always prints 2000.
        System.out.println(counter[0]);
    }
}