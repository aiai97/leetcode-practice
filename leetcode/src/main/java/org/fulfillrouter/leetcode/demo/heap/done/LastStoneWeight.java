package org.fulfillrouter.leetcode.demo.heap.done;

import java.util.Comparator;
import java.util.PriorityQueue;

// passed -> beat 99%, no need to do it again
//https://leetcode.com/problems/number-of-provinces/submissions/1466425343/
public class LastStoneWeight {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> q = new PriorityQueue(Comparator.reverseOrder());
        for(int num:stones){
            q.add(num);
        }
        while(q.size() > 1){
            int toAdd = q.remove()-q.remove();
            if(toAdd > 0){
                q.add(toAdd);
            }
        }

        return q.size() == 1 ? q.peek(): 0;
    }
}