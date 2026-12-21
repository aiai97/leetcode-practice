package org.fulfillrouter.leetcode.demo.backtrack.middle;

import java.util.HashSet;
import java.util.Set;

public class Nqueens {

    Set<Integer> colSet = new HashSet<>();
    Set<Integer> diagonal1 = new HashSet<>();
    Set<Integer> diagonal2 = new HashSet<>();

    public int totalNQueens(int n) {
        return backtrack(0, n);
    }

    // failed
    private int backtrack(int row, int n) {

        if (row == n) {
            return 1;
        }

        int count = 0;
        for (int col = 0; col < n; col++) {

            int d1 = row - col; // failed here because I didn't consider the negative value
            int d2 = row + col;  // failed here

            if (colSet.contains(col)
                    || diagonal1.contains(d1)
                    || diagonal2.contains(d2)) {
                continue;
            }

            colSet.add(col);
            diagonal1.add(d1);
            diagonal2.add(d2);

            count += backtrack(row + 1, n);

            colSet.remove(col);
            diagonal1.remove(d1);
            diagonal2.remove(d2);
        }

        return count;
    }
}

