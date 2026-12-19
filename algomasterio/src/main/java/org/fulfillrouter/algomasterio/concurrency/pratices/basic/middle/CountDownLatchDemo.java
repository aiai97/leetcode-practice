package org.fulfillrouter.algomasterio.concurrency.pratices.basic.middle;

public class CountDownLatchDemo {
}
class CountDownLatch {
    private final Object lock = new Object();
    private int count;

    public CountDownLatch(int initialCount) {
        count = initialCount;
    }

    public void countDown() {
        synchronized(lock){
            if(count <= 0) return; // something that cannot be done
            count--;
            if(count == 0){ // something that must be done
                lock.notifyAll();
            }
        }
    }

    public void await() throws InterruptedException {
        synchronized(lock){
            while(count > 0){  // something that must be done
                lock.wait();
            }
        }
    }

    public int getCount() {
        synchronized(lock){
            return count;
        }
    }
}



class Main6 {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(4);
        // 4 users, 10,20,30,40 -> 100
        int[] results = new int[4];
        for (int i = 0; i < 4; i++) {
            final int id = i;  // only final here
            new Thread(()->{
                results[id] = (id + 1) * 10; // every user change its res
                latch.countDown();
            }).start();
        }

        latch.await();
        int sum = 0;
        for (int i = 0; i < results.length; i++) {
            sum += results[i];
        }
        System.out.println(sum == 100);

    }
}
