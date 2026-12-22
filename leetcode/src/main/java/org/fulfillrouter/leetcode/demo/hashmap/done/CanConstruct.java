package org.fulfillrouter.leetcode.demo.hashmap.done;

public class CanConstruct {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] count = new int[26];
        for(char ch:magazine.toCharArray()){
            count[ch - 'a']++;
        }

        for(char ch:ransomNote.toCharArray()){
            count[ch - 'a']--;

            if(count[ch - 'a'] < 0) return false;
        }
        return true;

    }
}