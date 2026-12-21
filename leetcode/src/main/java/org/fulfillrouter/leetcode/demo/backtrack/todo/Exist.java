package org.fulfillrouter.leetcode.demo.backtrack.todo;

public class Exist {
    public boolean  v(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(dfs(board,i,j,word,0)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board,int i,int j,String word,int index){
        if(index == word.length()) return true;
        if(i < 0 || i >= board.length || j < 0 || j >= board[0].length ||
                board[i][j] != word.charAt(index) ){
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#';
        int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
        for(int[] direction: directions){
            int nextRow = i + direction[0];
            int nextCol = j + direction[1];
            if(dfs(board,nextRow,nextCol,word,index+1)){
                return true;
            }
        }
        board[i][j] = temp;
        return false;
    }
}