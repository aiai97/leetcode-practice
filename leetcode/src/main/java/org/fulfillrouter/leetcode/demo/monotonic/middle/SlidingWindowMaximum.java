package org.fulfillrouter.leetcode.demo.monotonic.middle;

import java.util.ArrayDeque;
import java.util.Deque;

// failed-> I used brute force to solve it, but it will cause TLE.
// https://leetcode.com/problems/sliding-window-maximum/submissions/2164022176/

public class SlidingWindowMaximum{
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length - k + 1];
        Deque<Integer> queue = new ArrayDeque<>();
        for(int i = 0; i < nums.length; i++){
            // descending + check the beginning of the window stale before adding new element & after adding new element
            while(!queue.isEmpty() && nums[i] > nums[queue.peekLast()]){ // failed, while
                queue.pollLast();
            }
            if(!queue.isEmpty() && i - k == queue.getFirst()){
                queue.pollFirst();
            }
            queue.offerLast(i);
            if(i >= k - 1){
                ans[i - k + 1] = nums[queue.peekFirst()];
            }
        }
        return ans;
    }
}
