package org.fulfillrouter.leetcode.demo.stack.done;

public class RemoveDuplicates {
    public String removeDuplicates(String s) {

        StringBuilder stack = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if(!stack.isEmpty() && stack.charAt(stack.length() - 1) == ch){
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(ch);
            }
        }
        return stack.toString();
    }
}
