package org.fulfillrouter.leetcode.demo.backtrack.done;

import java.util.ArrayList;
import java.util.List;

// passed
public class Combinations {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(1,k,n,new ArrayList<Integer>(),res);
        return res;
    }

    private void backtrack(int index, int k,int n,List<Integer> curr,List<List<Integer>> res){
        if(curr.size() == k){
            res.add(new ArrayList<>(curr));
            return;
        }

        for(int i = index; i <= n; i++){
            curr.add(i);
            backtrack(i+1,k,n,curr,res);
            curr.remove(curr.size()-1);
        }
    }
}