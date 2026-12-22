package org.fulfillrouter.leetcode.demo.hashmap.todo;

import java.util.HashMap;
import java.util.Map;

public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int ans = 0;
        int j = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (map.containsKey(ch)) {
                // abba, don't want to move j to the first b
                // j = map.get(ch) + 1; avoid repeating character
                j = Math.max(j, map.get(ch) + 1);
            }

            ans = Math.max(ans, i - j + 1);
            map.put(ch, i);
        }

        return ans;
    }
}