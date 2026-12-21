package org.fulfillrouter.leetcode.demo.backtrack.middle;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinations {
    private final String[] map = {
            "",     // 0
            "",     // 1 (no letters)
            "abc",  // 2
            "def",  // 3
            "ghi",  // 4
            "jkl",  // 5
            "mno",  // 6
            "pqrs", // 7
            "tuv",  // 8
            "wxyz"  // 9
    };

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<String>();
        dfs(0,new StringBuilder(""),res,digits);
        return res;
    }

    private void dfs(int index,StringBuilder curr, List<String> res,String digits){
        if(index == digits.length()){
            res.add(String.valueOf(curr));
            return;
        }

        String possibleStrs = map[digits.charAt(index) - '0'];
        for(char ch:possibleStrs.toCharArray()){
            curr.append(ch);
            dfs(index+1,curr,res,digits);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}
