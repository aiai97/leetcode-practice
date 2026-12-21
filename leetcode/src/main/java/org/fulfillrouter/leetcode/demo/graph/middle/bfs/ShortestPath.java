package org.fulfillrouter.leetcode.demo.graph.middle.bfs;

import java.util.LinkedList;
import java.util.Queue;

class State{
    int row;
    int col;
    int step;
    int obstacle;

    State(int row,int col,int step,int obstacle){
        this.row = row;
        this.col = col;
        this.step = step;
        this.obstacle = obstacle;
    }
}

public class ShortestPath {
    int[][] directions = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
    private boolean isValidCell(int row, int col, int[][] grid){
        return 0 <= row && row < grid.length && 0 <= col && col < grid[0].length;
    }
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<State> queue = new LinkedList<>();
        boolean[][] seen = new boolean[m][n];
        queue.add(new State(0,0,1,0));
        seen[0][0] = true;
        while(!queue.isEmpty()){
            // for(int i = 0; i < queue.size();i++){
            State state = queue.remove();
            if(state.row == m - 1 && state.col == n - 1){
                return state.step;
            }
            for(int[] direction:directions){
                int nextRow = direction[0] + state.row;
                int nextCol= direction[1] + state.col;
                if(isValidCell(nextRow,nextCol,grid) && !seen[nextRow][nextCol]){
                    if(grid[nextRow][nextCol] == 1 && state.obstacle < k){ // if it is obstacle and we can still remove it
                        queue.add(new State(nextRow,nextCol,state.step+1,state.obstacle+1));
                    }else if(grid[nextRow][nextCol] == 0){
                        queue.add(new State(nextRow,nextCol,state.step+1,state.obstacle));
                    }else{
                        continue;
                    }
                    seen[nextRow][nextCol] = true;
                }
            }
            // }
        }
        return -1;
    }
}