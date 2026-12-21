package org.fulfillrouter.leetcode.demo.tree.middle;

public class ClosestValue {
    double bestGap = Double.MAX_VALUE;

    public int closestValue(TreeNode root, double target) {
        int res = root.val;
        bestGap = Math.abs(res - target);

        while (root != null) { // iterative
            double currGap = Math.abs(root.val - target);

            if (currGap < bestGap ||
                    (currGap == bestGap && root.val < res)) {
                res = root.val;
                bestGap = currGap;
            }

            if (target < root.val) {
                root = root.left;
            } else if (target > root.val) {
                root = root.right;
            } else {
                return root.val;
            }
        }

        return res;
    }
}
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    double minGap = Double.MAX_VALUE;
    int res;

    public int closestValue(TreeNode root, double target) {
        dfs(root, target);
        return res;
    }

    public void dfs(TreeNode node, double target) {
        if (node == null) return;

        double currGap = Math.abs(node.val - target);

        if (currGap < minGap ||  (currGap == minGap && node.val < res)) { // failed， 3 > 4
            minGap = currGap;
            res = node.val;
        }

        dfs(node.left, target);
        dfs(node.right, target);
    }
}