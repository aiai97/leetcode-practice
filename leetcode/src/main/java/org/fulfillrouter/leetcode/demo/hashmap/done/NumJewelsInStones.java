package org.fulfillrouter.leetcode.demo.hashmap.done;

public class NumJewelsInStones {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for(int i = 0; i < stones.length();i++){
            if(jewels.indexOf(stones.charAt(i)) != -1){
                count++;
            }
        }
        return count;
    }
}