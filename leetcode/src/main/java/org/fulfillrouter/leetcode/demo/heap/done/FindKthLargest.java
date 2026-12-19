package org.fulfillrouter.leetcode.demo.heap.done;


import java.util.PriorityQueue;

class FindKthLargest {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for (int num : nums) {
            q.add(num);
            if(q.size() > k){
                q.remove();
            }
        }
        return q.peek();
    }
}
//public class FindKthLargest {
//    public int findKthLargest(int[] nums, int k) {
//        PriorityQueue<Integer> q = new PriorityQueue<>(Comparator.reverseOrder());
//        for (int num : nums) {
//            q.add(num);
//        }
//
//        int count = 0;
//        int res = 0;
//        while(count < k){
//            count++;
//            res = q.remove();
//        }
//        return res;
//    }
//}