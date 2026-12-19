package org.fulfillrouter.algomasterio.concurrency.pratices.basic.middle;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCoordinator {

    final ReentrantReadWriteLock rwl; // I didn't use final here, but it should be final because we don't want to change the reference of rwl after initialization
    public ReadWriteCoordinator() {
        rwl = new ReentrantReadWriteLock();
    }

    public void read(Runnable readTask) {
        rwl.readLock().lock(); // get read lock
        // readTask.run() performs one read. Do not change or remove this line.
        try {
            readTask.run();
        } finally {
            rwl.readLock().unlock();
        }
    }

    public void write(Runnable writeTask) {
        rwl.writeLock().lock(); // get write lock
        // writeTask.run() performs one write. Do not change or remove this line.
        try {
            writeTask.run();
        } finally {
            rwl.writeLock().unlock();
        }
    }
}
class Main5 {
    public static void main(String[] args) throws InterruptedException {
        // 2 writers and 2 readers, each writer writes 500 times, each reader reads 500 times concurrently,
        // the final value should be 2 * 500 = 1000,
        ReadWriteCoordinator coordinator = new ReadWriteCoordinator();
        int[] counter = {0};

        Runnable writingTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 500; i++) {
                    coordinator.write(() -> {
                        counter[0]++;
                    });
                }
            }
        };

        Runnable readTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 500; i++) {
                    coordinator.read(() -> {
                        int value = counter[0];
                    });
                }
            }
        };


        Thread writer = new Thread(writingTask);
        Thread writer2 = new Thread(writingTask);
        Thread reader = new Thread(readTask);
        Thread reader2 = new Thread(readTask);

        writer.start();
        writer2.start();
        reader.start();
        reader2.start();

        writer.join();
        writer2.join();
        reader.join();
        reader2.join();
        System.out.println(counter[0]);

    }
}
