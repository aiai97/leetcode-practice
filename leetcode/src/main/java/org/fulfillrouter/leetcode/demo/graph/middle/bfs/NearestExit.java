package org.fulfillrouter.leetcode.demo.graph.middle.bfs;

//
// class State {
//    int row;
//    int col;
//    int steps;
//
//    State(int row, int col, int steps) {
//        this.row = row;
//        this.col = col;
//        this.steps = steps;
//    }
//}
//public class NearestExit {
//    int[][] directions = {
//            {-1, 0},
//            {1, 0},
//            {0, -1},
//            {0, 1}
//    };
//
//    public int nearestExit(char[][] maze, int[] entrance) {
//
//        int m = maze.length;
//        int n = maze[0].length;
//
//        int startRow = entrance[0];
//        int startCol = entrance[1];
//
//        Queue<State> queue = new LinkedList<>();
//
//        queue.offer(new State(startRow, startCol, 0));
//        maze[startRow][startCol] = '+';
//
//        while (!queue.isEmpty()) {
//
//            State state = queue.poll();
//            int row = state.row;
//            int col = state.col;
//            int steps = state.steps;
//
//            for (int[] direction : directions) {
//                int nextRow = row + direction[0];
//                int nextCol = col + direction[1];
//
//                if (!isValid(nextRow, nextCol, maze)) {
//                    continue;
//                }
//                // rewrite all these
//                int nextSteps = steps + 1;
//                if (nextRow == 0 || nextRow == m - 1
//                        || nextCol == 0 || nextCol == n - 1) {
//                    return nextSteps;
//                }
//                maze[nextRow][nextCol] = '+';
//                queue.offer(new State(nextRow, nextCol, nextSteps));
//                // rewrite all these
//            }
//        }
//
//        return -1;
//    }
//
//    private boolean isValid(int row, int col, char[][] maze) {
//        int m = maze.length;
//        int n = maze[0].length;
//        return row >= 0 && row < m
//                && col >= 0 && col < n
//                && maze[row][col] == '.';
//    }
//}
