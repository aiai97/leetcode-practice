package org.fulfillrouter.leetcode.demo.heap.done;

import java.util.Comparator;
import java.util.PriorityQueue;

// beats 64
public class MinStoneSum {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> q = new PriorityQueue(Comparator.reverseOrder());
        int sum = 0;
        for(int num:piles){
            q.add(num);
            sum += num;
        }
        int time = 0;
        while(!q.isEmpty() && time < k){
            time++;
            int num = q.remove();
            int subtracted = (int)(num / 2);
            q.add(num - subtracted);
            sum -= subtracted;
        }

        return sum;
    }
}