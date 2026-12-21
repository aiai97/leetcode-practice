package org.fulfillrouter.leetcode.demo.graph.middle.implicit;

import java.util.*;

public class LadderLength {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord))
            return 0;

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(beginWord);
        visited.add(beginWord);

        int steps = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String current = queue.poll();


                // rewrite here
                for (int j = 0; j < current.length(); j++) {
                    for (char c = 'a'; c <= 'z'; c++) {
                        String mutated = current.substring(0,j) + c + current.substring(j+1);
                        if(current.equals(mutated)){
                            continue;
                        }

                        if (mutated.equals(endWord)) {
                            return steps + 1;
                        }

                        if (wordSet.contains(mutated) && !visited.contains(mutated)) {
                            visited.add(mutated);
                            queue.offer(mutated);
                        }
                    }
                }
            }
            steps++;
        }

        return 0;
    }
}
