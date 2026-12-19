package org.fulfillrouter.leetcode.demo.queue.middle;

import java.util.LinkedList;
import java.util.Queue;

// I wrote it out but I still need to run the tests to test it
public class MovingAverage {
    int size;
    double sum = 0.0;
    int maxSize;
    Queue<Integer> queue;

    public MovingAverage(int size) {
        this.maxSize = size;
        this.size = 0;
        queue = new LinkedList<>();
    }

    public double next(int val) {
        sum += val;

        if(queue.size() == maxSize){
            int staleNum = (int) queue.poll();
            sum -= staleNum;
        }

        queue.offer(val); // attention

        if(size < maxSize){
            size++;
        }

        return sum / size;
    }
}

/**
 * Your MovingAverage object will be instantiated and called as such:
 * MovingAverage obj = new MovingAverage(size);
 * double param_1 = obj.next(val);
 */