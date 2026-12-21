package org.fulfillrouter.leetcode.demo.graph.middle.dfs;


import java.util.*;

// almost finish ->
class KeysAndRooms {
    Map<Integer, List<Integer>> map = new HashMap<>();
    Set<Integer> seen = new HashSet<>();
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        for(int i = 0; i < n;i++){
            map.put(i,new ArrayList<Integer>());
        }
        for(int i = 0; i < n;i++){  // this part, wait and see, because some tools
            for(int key:rooms.get(i)){
                map.get(i).add(key);
            }
        }  // this part,

        dfs(0);
        return seen.size() == n;
    }

    private void dfs(int node){
        if(seen.contains(node)) return;
        seen.add(node);
        for(int neighbor:map.get(node)){
            dfs(neighbor);
        }
    }
}
// failed, need to do it again
//public class KeysAndRooms {
//    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
//        Set<Integer> seen = new HashSet<>();
//        dfs(0, rooms, seen);
//        return seen.size() == rooms.size();
//    }
//
//    private void dfs(int room, List<List<Integer>> rooms, Set<Integer> seen) {
//        if (seen.contains(room)) {
//            return;
//        }
//        seen.add(room);
//
//        for (int key : rooms.get(room)) {
//            dfs(key, rooms, seen);
//        }
//    }
//}