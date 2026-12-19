package org.fulfillrouter.leetcode.demo.heap.middle;

import java.util.PriorityQueue;

public class KClosest {
    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<int[]> heap = new PriorityQueue<>((p1, p2) -> {
            long d1 = (long) p1[0] * p1[0] + (long) p1[1] * p1[1];
            long d2 = (long) p2[0] * p2[0] + (long) p2[1] * p2[1];  // here
            return Long.compare(d2, d1); // here
        });

        for (int[] point : points) {
            heap.add(point);
            if (heap.size() > k) {
                heap.remove();
            }
        }

        int[][] result = new int[k][2]; // here: not familiar with grammar

        for (int i = 0; i < k; i++) {
            result[i] = heap.remove();
        }

        return result;
    }
}