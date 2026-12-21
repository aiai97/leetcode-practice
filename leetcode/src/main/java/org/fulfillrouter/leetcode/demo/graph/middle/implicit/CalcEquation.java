package org.fulfillrouter.leetcode.demo.graph.middle.implicit;

import java.util.*;

public class CalcEquation {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String,Double>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double val = values[i];

            graph.putIfAbsent(a, new HashMap<>());
            graph.putIfAbsent(b, new HashMap<>());
            graph.get(a).put(b, val);
            graph.get(b).put(a, 1.0 / val);
        }

        double[] res = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);
            Set<String> visited = new HashSet<>();
            res[i] = dfs(start, end, visited, graph);
        }
        return res;

    }

    private double dfs(String cur, String target, Set<String> visited, Map<String, Map<String, Double>> graph) {
        // either get there or fail
        if (!graph.containsKey(cur) || !graph.containsKey(target)) return -1.0;
        if (cur.equals(target)) return 1.0;

        visited.add(cur);

        for (Map.Entry<String, Double> neighbor : graph.get(cur).entrySet()) {
            if (visited.contains(neighbor.getKey())) continue;
            double product = dfs(neighbor.getKey(), target, visited, graph);
            if (product != -1.0) return product * neighbor.getValue();
        }

        return -1.0;
    }
}