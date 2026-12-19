package org.fulfillrouter.algomasterio.concurrency.pratices.basic.Functional;

public class Payment {

    public static boolean processPayment(
            double amount, Runnable onSuccess) {

        if (amount <= 0) {
            return false;
        }

        // Simulate successful payment
        System.out.println("Payment completed.");

        onSuccess.run();

        return true;
    }

    public static void main(String[] args) {
        // TODO 1: Send a confirmation email
        processPayment(100, () -> System.out.println("Sending confirmation email..."));

// TODO 2: Update the order status
        processPayment(200, () -> System.out.println("Updating order status..."));

// TODO 3: Generate an invoice
        processPayment(300, () -> System.out.println("Generating invoice..."));
    }
}
