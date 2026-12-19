package org.fulfillrouter.leetcode.demo.heap.done;

import java.util.PriorityQueue;

public class KthLargest {

    private PriorityQueue<Integer> q;
    private int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        q = new PriorityQueue<>();

        for (int num : nums) {
            q.add(num);
        }
    }

    public int add(int val) {
        q.add(val);
        while(q.size() > this.k){
            q.remove();
        }
        return q.peek();
    }
}
