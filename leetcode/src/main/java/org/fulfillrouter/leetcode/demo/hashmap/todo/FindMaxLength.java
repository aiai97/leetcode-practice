package org.fulfillrouter.leetcode.demo.hashmap.todo;

import java.util.HashMap;
import java.util.Map;

public class FindMaxLength {
    public int findMaxLength(int[] nums) {
        int maxLen = 0;
        int balance = 0;

        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i = 0; i < nums.length; i++){
            balance += (nums[i] == 1) ? 1 : -1;
            if(map.containsKey(balance)){
                maxLen = Math.max(maxLen,i - map.get(balance));
            }else{
                map.put(balance,i);
            }
        }
        return maxLen;
    }
}