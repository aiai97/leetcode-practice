package org.fulfillrouter.leetcode.demo.intervals;

import java.util.ArrayList;
import java.util.List;


// failed
public class SummaryRanges {
    public List<String> summaryRanges(int[] nums) {
        List<String> ranges = new ArrayList<>();
        for(int i = 0; i < nums.length;i++){
            int start = nums[i];
            while((i < nums.length -1 )  && (nums[i] + 1 == nums[i+1])){
                i++;
            } // record start + record boundary

            if(nums[i] != start){
                ranges.add(start+"->"+nums[i]);
            }else{
                ranges.add(String.valueOf(start));
            }
        }
        return ranges;
    }
}