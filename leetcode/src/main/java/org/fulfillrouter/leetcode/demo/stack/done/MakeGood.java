package org.fulfillrouter.leetcode.demo.stack.done;

public class MakeGood {
    public String makeGood(String s) {
        StringBuilder ans = new StringBuilder();

        for (char currChar : s.toCharArray()) {
            if (ans.length() > 0 &&
                    Math.abs(ans.charAt(ans.length() - 1) - currChar) == 32) {
                ans.deleteCharAt(ans.length() - 1);
            } else {
                ans.append(currChar);
            }
        }

        return ans.toString();
    }
}