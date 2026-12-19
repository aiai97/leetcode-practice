package org.fulfillrouter.algomasterio.concurrency.pratices.basic.todo.concurrencypatterns;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ClosableBoundedQueue {
    private final Queue<Integer> queue = new ArrayDeque<>();
    private final int capacity;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();
    private boolean closed;

    public ClosableBoundedQueue(int capacity) {
        this.capacity = capacity;
    }

    public void put(int item) throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (queue.size() == capacity && !closed) {
                notFull.await();
            }
            if (closed) {
                throw new IllegalStateException("queue is closed");
            }
            queue.offer(item);
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public Integer take() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (queue.isEmpty() && !closed) {
                notEmpty.await();
            }
            if (queue.isEmpty()) { // here
                return null;
            }
            int item = queue.remove();
            notFull.signal();
            return item;
        } finally {
            lock.unlock();
        }
    }

    public void close() {
        lock.lock();
        try {
            if (!closed) {
                closed = true;
                notFull.signalAll(); // here
                notEmpty.signalAll(); //here
            }
        } finally {
            lock.unlock();
        }
    }
}

class Main5 {
    public static void main(String[] args) throws InterruptedException {
        ClosableBoundedQueue queue = new ClosableBoundedQueue(3);
        long[] totals = new long[2];

        Thread firstProducer = new Thread(() -> {
            try {
                for (int item = 1; item <= 300; item++) {
                    queue.put(item);
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });
        Thread secondProducer = new Thread(() -> {
            try {
                for (int item = 301; item <= 600; item++) {
                    queue.put(item);
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });
        Thread firstConsumer = new Thread(() -> {
            try {
                while (true) {
                    Integer item = queue.take();
                    if (item == null) {
                        break;
                    }
                    totals[0] += item;
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });
        Thread secondConsumer = new Thread(() -> {
            try {
                while (true) {
                    Integer item = queue.take();
                    if (item == null) {
                        break;
                    }
                    totals[1] += item;
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

        firstProducer.start();
        secondProducer.start();
        firstConsumer.start();
        secondConsumer.start();

        firstProducer.join();
        secondProducer.join();
        queue.close();
        firstConsumer.join();
        secondConsumer.join();

        // Closing after both producers finish lets the consumers drain every
        // accepted item from 1 to 600 exactly once, so this always prints 180300.
        System.out.println(totals[0] + totals[1]);
    }
}