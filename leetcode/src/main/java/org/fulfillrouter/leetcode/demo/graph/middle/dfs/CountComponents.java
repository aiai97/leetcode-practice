package org.fulfillrouter.leetcode.demo.graph.middle.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountComponents {
    private Map<Integer, List<Integer>> graph = new HashMap<>();
    private boolean[] seen;

    public int countComponents(int n, int[][] edges) {
        graph = new HashMap<>();
        seen = new boolean[n];

        buildGraph(n, edges);

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (seen[i]) continue;

            count++;
            dfs(i);
        }

        return count;
    }

    private void buildGraph(int n, int[][] edges) {
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];

            graph.get(a).add(b);
            graph.get(b).add(a);
        }
    }

    // rewrite
    private void dfs(int currNode) {
        seen[currNode] = true;

        for (int nextNode : graph.get(currNode)) {
            if (seen[nextNode]) continue;

            dfs(nextNode);
        }
    }
}
