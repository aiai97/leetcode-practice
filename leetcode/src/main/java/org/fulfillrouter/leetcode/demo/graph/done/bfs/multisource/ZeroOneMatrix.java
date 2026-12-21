package org.fulfillrouter.leetcode.demo.graph.done.bfs.multisource;

// pass， but I wish I could optimize it to use less space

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
class Solution {
    int[][] directions = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};

    private boolean isValidCell(int row, int col, int[][] grid){
        return 0 <= row && row < grid.length && 0 <= col && col < grid[0].length && grid[row][col] == 1;
    }

    private String convertToHash(int row, int col){
        return String.valueOf(row) + "," + String.valueOf(col);
    }

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        Queue<State> queue = new LinkedList<>();
        Set<String> seen = new HashSet<>();

        for(int i = 0; i < m;i++){
            for(int j = 0; j < n;j++){
                if(mat[i][j] == 0){
                    queue.add(new State(i,j,0));
                    seen.add(convertToHash(i,j));
                }
            }
        }
        while(!queue.isEmpty()){
            // for(int i = 0; i < queue.size();i++){
            State state = queue.remove();
            for(int[] direction:directions){
                int nextRow = direction[0] + state.row;
                int nextCol= direction[1] + state.col;
                if(isValidCell(nextRow,nextCol,mat) && !seen.contains(convertToHash(nextRow,nextCol))){
                    queue.add(new State(nextRow,nextCol,state.step+1));
                    seen.add(convertToHash(nextRow,nextCol));
                    mat[nextRow][nextCol] = state.step + 1;
                }
            }
            // }
        }
        return mat;
    }
}
//public class ZeroOneMatrix {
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
//class Solution {
//    int m;
//    int n;
//    int[][] directions = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
//
//    public int[][] updateMatrix(int[][] mat) {
//        m = mat.length;
//        n = mat[0].length;
//
//        Queue<State> queue = new LinkedList<>();
//        boolean[][] seen = new boolean[m][n];
//
//        for (int row = 0; row < m; row++) {
//            for (int col = 0; col < n; col++) {
//                if (mat[row][col] == 0) {
//                    queue.add(new State(row, col, 1));
//                    seen[row][col] = true;
//                }
//            }
//        }
//
//        while (!queue.isEmpty()) {
//            State state = queue.remove();
//            int row = state.row, col = state.col, steps = state.steps;
//
//            for (int[] direction: directions) {
//                int nextRow = row + direction[0], nextCol = col + direction[1];
//                if (valid(nextRow, nextCol, mat) && !seen[nextRow][nextCol]) {
//                    seen[nextRow][nextCol] = true;
//                    queue.add(new State(nextRow, nextCol, steps + 1));
//                    mat[nextRow][nextCol] = steps;
//                }
//            }
//        }
//
//        return mat;
//    }
//
//    public boolean valid(int row, int col, int[][] mat) {
//        return 0 <= row && row < m && 0 <= col && col < n && mat[row][col] == 1;
//    }
//}