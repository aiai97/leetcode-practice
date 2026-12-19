package org.fulfillrouter.leetcode.demo.hashmap.done;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AreOccurrencesEqual {
    public boolean areOccurrencesEqual(String s) {
        Map<Character,Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        map.values().forEach(set::add);
        return set.size() == 1;
    }
}