package org.fulfillrouter.leetcode.demo.dynamicprogramming.done.direction1;

import java.util.HashMap;


//  pass
public class HouseRobber {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int[] res = new int[n];
        res[0] = nums[0];
        res[1] = Math.max(nums[0],nums[1]);
        for(int i = 2; i < n; i++){
            res[i] =  Math.max(res[i-1],res[i-2]+nums[i]);
        }
        return res[n-1];
    }
}

class HouseRobberDPSolution {
    HashMap<Integer,Integer> memo;
    public int rob(int[] nums) {
        memo = new HashMap<>();
        return dp(nums.length-1,nums);
    }

    private int dp(int i, int[] nums){
        if(i == 0) return nums[i]; // failed, the index
        if(i == 1) return Math.max(nums[0],nums[1]);
        if(memo.containsKey(i)){
            return memo.get(i);
        }
        int ans = Math.max(dp(i-1,nums),dp(i-2,nums)+nums[i]);
        memo.put(i,ans);
        return ans;
    }
}
