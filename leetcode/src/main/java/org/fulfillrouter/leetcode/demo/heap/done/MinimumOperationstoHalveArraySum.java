package org.fulfillrouter.leetcode.demo.heap.done;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MinimumOperationstoHalveArraySum {
}
// misunderstood the question, need to push back the middle res
// https://leetcode.com/problems/minimum-operations-to-halve-array-sum/description/
class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> q = new PriorityQueue(Comparator.reverseOrder());
        double sum = 0;
        for(int num:nums){
            q.add((double)num);
            sum += num;
        }

        double target = sum / 2;
        double currSum = 0;
        int count = 0;
        while(!q.isEmpty()){
            double num = q.remove();
            currSum += num / 2;
            q.add(num / 2); // here
            count++;
            if(currSum >= target) break;
        }
        return count;
    }
}