package org.fulfillrouter.leetcode.demo.hashmap.middle;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MaxNumberOfBalloons {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> map = new HashMap<>();

        for (char ch : text.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int min = Integer.MAX_VALUE;

        for(char ch: Arrays.asList('b','a','n')){
            min = Math.min(map.getOrDefault(ch,0),min);
        }

        int duplicateMin = Math.min(
                map.getOrDefault('l', 0) / 2,
                map.getOrDefault('o', 0) / 2
        );

        min = Math.min(min, duplicateMin);
        return min;
    }
}