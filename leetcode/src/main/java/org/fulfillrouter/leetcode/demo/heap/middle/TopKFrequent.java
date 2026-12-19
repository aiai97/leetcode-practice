package org.fulfillrouter.leetcode.demo.heap.middle;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

// failed
public class TopKFrequent {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> count = new HashMap<>();
        for(int num:nums){
            count.put(num, count.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> count.get(a) - count.get(b));
        for(int n: count.keySet()){
            heap.add(n);
            if(heap.size() > k){
                heap.remove();
            }
        }

        int[] top = new int[k];
        for(int i = k-1; i >= 0; --i){
            top[i] = heap.remove();
        }
        return top;
    }
}

// 1，1，1，2，2，3
// 1，2，3
// 3，2，1

// heap, maxHeap
//