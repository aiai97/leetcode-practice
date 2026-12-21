package org.fulfillrouter.leetcode.demo.graph.done.bfs;

// failed -> need to do it again

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

class State{
    int row;
    int col;
    int step;

    State(int row,int col,int step){
        this.row = row;
        this.col = col;
        this.step = step;
    }
}

class ShortestPathinBinaryMatrix {
    int[][] directions = new int[][]{{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}};
    private boolean isValidCell(int row, int col, int[][] grid){
        return 0 <= row && row < grid.length && 0 <= col && col < grid[0].length && grid[row][col] == 0; // here int not character
    }

    private String convertToHash(int row, int col){
        return String.valueOf(row) + "," + String.valueOf(col);
    }
    public int shortestPathBinaryMatrix(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        if(grid[0][0] == 1 || grid[m-1][n-1] == 1){ // failed to notice the base cases
            return -1;
        }
        Queue<State> queue = new LinkedList<>();
        Set<String> seen = new HashSet<>();
        queue.add(new State(0,0,1));
        seen.add(convertToHash(0,0));
        while(!queue.isEmpty()){
            // for(int i = 0; i < queue.size();i++){
            State state = queue.remove();
            if(state.row == m - 1 && state.col == n - 1){
                return state.step;
            }
            for(int[] direction:directions){
                int nextRow = direction[0] + state.row;
                int nextCol= direction[1] + state.col;
                if(isValidCell(nextRow,nextCol,grid) && !seen.contains(convertToHash(nextRow,nextCol))){
                    queue.add(new State(nextRow,nextCol,state.step+1));
                    seen.add(convertToHash(nextRow,nextCol)); // here failed
                }
            }
            // }
        }
        return -1;
    }
}


//public class ShortestPathinBinaryMatrix {
//}
//class State {
//    int row;
//    int col;
//    int steps;
//    State(int row, int col, int steps) {
//        this.row = row;
//        this.col = col;
//        this.steps = steps;
//    }
//}
//
//class Solution2 {
//    int n;
//    int[][] directions = new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
//
//    public int shortestPathBinaryMatrix(int[][] grid) {
//        if (grid[0][0] == 1) {
//            return -1;
//        }
//
//        n = grid.length;
//
//        // more convenient to use a 2d array instead of a set for seen
//        boolean[][] seen = new boolean[n][n];
//        seen[0][0] = true;
//        Queue<State> queue = new LinkedList<>();
//        queue.add(new State(0, 0, 1)); // row, col, steps
//
//        while (!queue.isEmpty()) {
//            State state = queue.remove();
//            int row = state.row, col = state.col, steps = state.steps;
//            if (row == n - 1 && col == n - 1) {
//                return steps;
//            }
//
//            for (int[] direction: directions) {
//                int nextRow = row + direction[0], nextCol = col + direction[1];
//                if (valid(nextRow, nextCol, grid) && !seen[nextRow][nextCol]) {
//                    seen[nextRow][nextCol] = true;
//                    queue.add(new State(nextRow, nextCol, steps + 1));
//                }
//            }
//        }
//
//        return -1;
//    }
//
//    public boolean valid(int row, int col, int[][] grid) {
//        return 0 <= row && row < n && 0 <= col && col < n && grid[row][col] == 0;
//    }
//}