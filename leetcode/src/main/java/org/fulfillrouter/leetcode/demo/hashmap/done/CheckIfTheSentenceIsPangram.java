package org.fulfillrouter.leetcode.demo.hashmap.done;

//passed -> no need to do it again
public class CheckIfTheSentenceIsPangram {

    public boolean checkIfPangram(String sentence) {
        boolean[] res = new boolean[26];
        for(char ch: sentence.toCharArray()){
            res[ch - 'a'] = true;
        }
        for(boolean flag:res){
            if(!flag) return false;
        }
        return true;
    }
}

// I don't like the second solution
class Solution {
    public boolean checkIfPangram(String sentence) {
        for(char ch='a';ch<='z';ch++){
            boolean isfound=false;
            for(int i=0;i<sentence.length();i++){
                if(sentence.charAt(i)==ch){
                    isfound=true;
                    break;
                }
            }
            if(!isfound) return false;
        }
        return true;
    }
}