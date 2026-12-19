package org.fulfillrouter.leetcode.demo.array.todo.prefixsum;

import java.util.HashMap;
import java.util.Map;

// pass
//https://leetcode.com/problems/count-number-of-nice-subarrays/
// Prefix[left-1]=Prefix[right]-k
public class CountNumberofNiceSubarrays {
    public int numberOfSubarrays(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap();
        int prefixSum = 0;
        map.put(0, 1);
        int count = 0;
        for(int num:nums){
            prefixSum += num % 2;
            if(map.containsKey(prefixSum - k)){
                count += map.get(prefixSum - k);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
    }