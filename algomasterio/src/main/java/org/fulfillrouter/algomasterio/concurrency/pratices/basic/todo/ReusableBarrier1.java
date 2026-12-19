package org.fulfillrouter.algomasterio.concurrency.pratices.basic.todo;

public class ReusableBarrier1 {
}

class ReusableBarrier2 {

    private final Object lock = new Object();
    private final int parties;

    private int arrived = 0;
    private int generation = 0;

    public ReusableBarrier2(int parties) {
        this.parties = parties;
    }

    public void await() throws InterruptedException {

        synchronized (lock) {

            // 1. Remember which generation this thread belongs to.
            int observedGeneration = generation;

            arrived++;

            if (arrived == parties) {

                // 2. Last thread completes this generation.
                arrived = 0;
                generation++;

                lock.notifyAll();

            }

                // 3. Wait until this generation is completed.
                while (generation == observedGeneration) {
                    lock.wait();
                }
        }
    }
}


 class Main1 {

    public static void main(String[] args) {

        ReusableBarrier barrier = new ReusableBarrier(3);

        Runnable worker = () -> {

            String name = Thread.currentThread().getName();

            try {
                for (int video = 1; video <= 2; video++) {

                    System.out.println(
                            name + " processing video " + video
                    );

                    // Simulate different processing times.
                    Thread.sleep(
                            name.equals("A") ? 100 :
                                    name.equals("B") ? 300 : 500
                    );

                    barrier.await();

                    System.out.println(
                            name + " passed video " + video
                    );
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        new Thread(worker, "A").start();
        new Thread(worker, "B").start();
        new Thread(worker, "C").start();
    }
}

