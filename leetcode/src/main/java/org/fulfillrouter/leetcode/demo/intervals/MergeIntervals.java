package org.fulfillrouter.leetcode.demo.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// failed
public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a, b)->Integer.compare(a[0], b[0]));  // failed
        List<int[]> res = new ArrayList<>();
        int[] prev = intervals[0]; // mark the previous element
        for (int i = 1;i < intervals.length;i++) {
            int[] curr = intervals[i];
            if(prev[1] >= curr[0]){
                prev[1] = Math.max(prev[1],curr[1]);
            }else{
                res.add(prev);
                prev = curr;
            }
        }
        res.add(prev);
        return res.toArray(new int[res.size()][]); // failed
    }
}