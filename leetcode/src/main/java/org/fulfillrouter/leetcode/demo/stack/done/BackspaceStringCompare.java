package org.fulfillrouter.leetcode.demo.stack.done;


import java.util.Stack;

public class BackspaceStringCompare {
    public boolean backspaceCompare(String s, String t) {
        return cleanUselessSymbols(s).equals(cleanUselessSymbols(t));
    }

    private String cleanUselessSymbols(String str){
        Stack<String> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(char ch:str.toCharArray()){
            if(ch != '#'){
                sb.append(ch);
            }else if(sb.length() > 0){
                sb.deleteCharAt(sb.length()-1);
            }
        }
        return sb.toString();
    }
}