package org.fulfillrouter.algomasterio.concurrency.pratices.basic;

import java.util.concurrent.locks.ReentrantLock;

public class ThreadSafeInventory {
    private int stock;
    private final ReentrantLock lock;


    public ThreadSafeInventory(int initialStock) {
        this.stock = initialStock;
        this.lock = new ReentrantLock();
    }

    public boolean tryPurchase(int quantity, Runnable onPurchased) {
        this.lock.lock();
        try {
            if(this.stock < quantity) {
                return false;
            }
            this.stock -= quantity;
        }finally {
            this.lock.unlock();
        }
        onPurchased.run();
        return true;
    }

    public void restock(int quantity) {
        this.lock.lock();
        try{
            this.stock += quantity;
        }finally{
            this.lock.unlock();
        }

    }

    public int available() {
        this.lock.lock();
        try {
            return stock;
        } finally {
            this.lock.unlock();
        }
    }
}

 class Main1 {
    public static void main(String[] args) throws InterruptedException {
        // 2 users , buy + sell 500 times concurrently,
        // the final stock should be 1000 + 2 * (500 * 3 - 500 * 2) = 2000

        ThreadSafeInventory inventory = new ThreadSafeInventory(1000);
        int[] callbackCalls = new int[2];

        Thread[] users  = new Thread[2];
        for (int i = 0; i < users.length; i++) {
            users[i] = new Thread(
                    () -> {
                        for (int j = 0; j < 500; j++) {
                            inventory.restock(3);
                            inventory.tryPurchase(2, () -> callbackCalls[0]++);
                        }
                    });
            users[i].start();
        }

        for (Thread user : users) {
            user.join();
        }

        System.out.println(callbackCalls[0] + callbackCalls[1]);
        System.out.println(inventory.available());
    }
}
