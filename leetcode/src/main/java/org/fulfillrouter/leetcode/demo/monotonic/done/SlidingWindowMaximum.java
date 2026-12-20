package org.fulfillrouter.leetcode.demo.monotonic.done;

import java.util.Deque;
import java.util.LinkedList;


// https://leetcode.com/problems/sliding-window-maximum/submissions/2164022176/

public class SlidingWindowMaximum{
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length - k + 1];
        Deque<Integer> queue = new LinkedList<>();
        for(int i = 0; i < nums.length; i++){
            while(!queue.isEmpty() && nums[queue.getLast()] < nums[i]){
                queue.pollLast();
            }
            queue.offerLast(i);

            if(i - k == queue.getFirst()){
                queue.pollFirst();
            }
            if(i >= k - 1){
                ans[i - k + 1] = nums[queue.peekFirst()];
            }
        }
        return ans;
    }
}
