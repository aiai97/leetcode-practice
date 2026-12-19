package org.fulfillrouter.leetcode.demo.heap.done;

import java.util.PriorityQueue;

public class ConnectSticks {
    public int connectSticks(int[] sticks) {
        if(sticks.length <= 1) return 0;
        PriorityQueue<Integer> q = new PriorityQueue();
        for(int num:sticks){
            q.add(num);
        }
        int total = 0;
        int count = 0;
        int size = sticks.length - 1;
        while(!q.isEmpty()){
            int num1 = q.remove();
            int num2 = q.remove();

            int cost = num1 + num2;
            q.add(cost);
            total += cost;
            count++;
            if(count == size){
                break;
            }
        }

        return total;
    }
}