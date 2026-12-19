package org.fulfillrouter.algomasterio.concurrency.pratices.basic.todo;

//failed
class ReusableBarrier {
    private final Object lock = new Object();
    private final int parties;
    private int arrived = 0;
    private int generation = 0;

    public ReusableBarrier(int parties) {
        this.parties = parties;
    }

    public void await() throws InterruptedException {
        synchronized (lock) {
            int observedGeneration = generation;
            arrived++;

            if (arrived == parties) {
                arrived = 0;
                generation++;
                lock.notifyAll();
                return;
            }
            // if before while, otherwise, always wait because generation won't be changed
            while (generation == observedGeneration) {
                lock.wait();
            }
        }
    }


//    public void await1() throws InterruptedException {
//        synchronized(lock){
//            // < parties, wait
//            // == parties, exec
//            curr++;
//            if(curr < count) lock.wait();
//            lock.notifyAll();
//        }
//    }


}

