package org.fulfillrouter.leetcode.demo.backtrack.todo;

import java.util.ArrayList;
import java.util.List;

public class AllPathsSourceTarget {

    private List<List<Integer>> results = new ArrayList<>();
    int target;

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        results = new ArrayList<>();
        target = graph.length - 1;
        List<Integer> path = new ArrayList<>();
        path.add(0);
        dfs(0, graph, path);
        return results;
    }

    private void dfs(int currNode, int[][] graph, List<Integer> path) {
        if (currNode == target) {
            results.add(path);
            return;
        }
        for (int nextNode : graph[currNode]) {
            List<Integer> nextPath = new ArrayList<>(path);
            nextPath.add(nextNode);
            dfs(nextNode, graph, nextPath);
        }
    }
}

class Solution {

    private List<List<Integer>> results = new ArrayList<>();

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        results = new ArrayList<>();

        List<Integer> path = new ArrayList<>();
        path.add(0);

        dfs(0, graph, path);

        return results;
    }

    private void dfs(int currNode, int[][] graph, List<Integer> path) {

        int target = graph.length - 1;

        if (currNode == target) {
            results.add(path);
            return;
        }

        for (int nextNode : graph[currNode]) {

            List<Integer> nextPath = new ArrayList<>(path);

            nextPath.add(nextNode);

            dfs(nextNode, graph, nextPath);
        }
    }
}

