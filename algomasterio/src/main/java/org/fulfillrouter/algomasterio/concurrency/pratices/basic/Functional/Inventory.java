package org.fulfillrouter.algomasterio.concurrency.pratices.basic.Functional;

import java.util.concurrent.locks.ReentrantLock;

public class Inventory {

    private final ReentrantLock lock;
    private int stock;

    public Inventory(int initialStock) {
        this.lock = new ReentrantLock();
        this.stock = initialStock;
    }

    public boolean tryPurchase(int quantity, Runnable onPurchased) {
        lock.lock();
        try {
            if (stock < quantity) {
                return false;
            }

            stock -= quantity;
        } finally {
            lock.unlock();
        }

        onPurchased.run();
        return true;
    }

    public static void main(String[] args) {
        Inventory inventory = new Inventory(10);
        // Action 1: Send an SMS
        inventory.tryPurchase(2, () -> {
            System.out.println("Sending SMS...");
        });

// Action 2: Send an email
        inventory.tryPurchase(2, () -> {
            System.out.println("Sending email...");
        });

// Action 3: Record a purchase log
        inventory.tryPurchase(2, () -> {
            System.out.println("Recording purchase...");
        });
    }


}
