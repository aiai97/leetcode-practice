package org.fulfillrouter.leetcode.demo.backtrack.done;

import java.util.ArrayList;
import java.util.List;

// pass
class Subset {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList();
        backtrack(0,nums,new ArrayList<Integer>(),res);
        return res;
    }

    private void backtrack(int index, int[] nums,List<Integer> curr,List<List<Integer>> res){
        res.add(new ArrayList<>(curr));
        for(int i = index; i < nums.length; i++){
            curr.add(nums[i]);
            backtrack(i+1,nums,curr,res);
            curr.remove(curr.size()-1);
        }
    }
}