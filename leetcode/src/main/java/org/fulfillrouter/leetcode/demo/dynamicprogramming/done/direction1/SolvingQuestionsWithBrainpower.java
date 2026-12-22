package org.fulfillrouter.leetcode.demo.dynamicprogramming.done.direction1;

import java.util.HashMap;
import java.util.Map;

// failed, but I almost wrote it correctly
public class SolvingQuestionsWithBrainpower {
    Map<Integer,Long> memo = new HashMap<>();
    public long mostPoints(int[][] questions) {
        return dp(0,questions);
    }

    public long dp(int i,int[][] questions){
        if(i >= questions.length){
            return 0;
        }
        if(memo.containsKey(i)) return memo.get(i);
        long ans = 0;
        int j = i+questions[i][1] + 1; // failed , forgot to add 1
        ans = Math.max(questions[i][0]+dp(j,questions),dp(i+1,questions));
        memo.put(i,ans);
        return memo.get(i);
    }
}

class Solution2 {
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; i++) {
            int j = Math.min(i + questions[i][1] + 1, n);

            // Option 1: skip the current question
            dp[i + 1] = Math.max(dp[i + 1], dp[i]); // i+1， go to next step

            // Option 2: solve the current question
            dp[j] = Math.max(dp[j], dp[i] + questions[i][0]);
        }

        return dp[n];
    }
}

class Solution3 {
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n + 1]; // n + 1 to avoid out of bounds

        for (int i = n - 1; i >= 0; i--) {
            int j = i + questions[i][1] + 1;
            // need to make sure we don't go out of bounds
            dp[i] = Math.max(questions[i][0] + dp[Math.min(j, n)], dp[i + 1]);
        }

        return dp[0];
    }
}

