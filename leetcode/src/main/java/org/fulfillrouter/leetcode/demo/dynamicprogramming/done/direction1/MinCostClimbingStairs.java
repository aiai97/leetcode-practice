package org.fulfillrouter.leetcode.demo.dynamicprogramming.done.direction1;


import java.util.HashMap;
import java.util.Map;

// easy -> passed
public class MinCostClimbingStairs {
    public int minCostClimbingStairs(int[] cost) {
        // to reach step i, how much it will cost
        int n = cost.length;
        int[] res = new int[n+1];
        for (int i = 2; i <= n; i++) {
            res[i] = Math.min(res[i-1] + cost[i-1],res[i-2] + cost[i-2]);
        }
        return res[n];
    }
}
// easy -> passed
class Solution {
    Map<Integer, Integer> memo = new HashMap<>();

    public int minCostClimbingStairs(int[] cost) {
        return dp(cost.length, cost);
    }

    public int dp(int i, int[] cost) {
        if(i <= 1) return 0;

        if(memo.containsKey(i)) return memo.get(i);

        memo.put(i,Math.min(cost[i-1] + dp(i-1,cost), cost[i-2]+dp(i-2,cost)));
        return memo.get(i);
    }
}