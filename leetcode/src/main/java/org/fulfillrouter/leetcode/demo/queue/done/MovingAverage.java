package org.fulfillrouter.leetcode.demo.queue.done;

import java.util.Deque;
import java.util.LinkedList;

public class MovingAverage {

    double sum = 0.0;
    int capacity;

    Deque<Integer> queue = new LinkedList<>();

    public MovingAverage(int size) {
        this.capacity = size;
    }

    public double next(int val) {
        queue.add(val);
        sum += val;
        while((int)queue.size() > this.capacity){
            sum-= queue.pop();
        }
        return sum / queue.size();
    }
}
