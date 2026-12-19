package org.fulfillrouter.algomasterio.concurrency.pratices;

// failed -> will do it next time
class VersionedSignal {
    private int version = 0; // I used to think I need to use AtomicInteger here,

    public synchronized int currentVersion() {
        return version;
    }

    public synchronized int awaitNext(int observedVersion)
            throws InterruptedException {

        while (version <= observedVersion) {
            wait();
        }

        return version;
    }

    public synchronized void signal() {
        version++;
        notifyAll();
    }
}

class Main4 {
    public static void main(String[] args) throws InterruptedException {
        // 2 users -> task: 500 times of signal() -> 1000 signals in total -> awaitNext(999) should return 1000
        VersionedSignal signal = new VersionedSignal();
       Thread[] users = new Thread[2];
       Runnable task = () -> {

           for (int i = 0; i < 500; i++) {
               signal.signal();
           }
       };

        for (int i = 0; i < users.length; i++) {
            users[i] = new Thread(task);
            users[i].start();
        }

        for (Thread user : users) {
            user.join();
        }

        signal.awaitNext(999);
        System.out.println("awaitNext(999) returns " + signal.currentVersion());
    }
}
