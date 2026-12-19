package org.fulfillrouter.leetcode.demo.backtrack.middle;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0,0,target,candidates,new ArrayList<Integer>(),res);
        return res;
    }

    private void backtrack(int index, int currSum,int target, int[] candidates,List<Integer> curr,List<List<Integer>> res){
        if(currSum == target){
            res.add(new ArrayList<Integer>(curr));
            return;
        }

        for(int i = index; i < candidates.length;i++){
            int candidate = candidates[i];
            if(currSum + candidate <= target){
                curr.add(candidate);
                // failed, start from current element + update currSum
                backtrack(i,currSum + candidate,target,candidates,curr,res);
                curr.remove(curr.size()-1);
            }
        }
    }
}