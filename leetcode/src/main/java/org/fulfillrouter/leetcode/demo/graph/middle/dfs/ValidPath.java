package org.fulfillrouter.leetcode.demo.graph.middle.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ValidPath {
    private Map<Integer, List<Integer>> graph = new HashMap<>();
    private boolean[] seen;

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        buildGraph(n, edges, graph);
        seen = new boolean[n];
        return dfs(source, destination);
    }

    private void buildGraph(int n, int[][] edges, Map<Integer, List<Integer>> graph) {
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

    private boolean dfs(int currNode, int destination) {
        if(currNode == destination) return true;
        seen[currNode] = true;
        for(int neighbor:graph.get(currNode)){
            if(seen[neighbor]) continue;
            seen[neighbor] = true;
            if(dfs(neighbor,destination)){  // if neighbor finds the right answer
                return true;
            }
        }
        return false;
    }
}