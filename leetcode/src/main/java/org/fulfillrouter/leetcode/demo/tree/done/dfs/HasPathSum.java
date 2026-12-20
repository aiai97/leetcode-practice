package org.fulfillrouter.leetcode.demo.tree.done.dfs;

public class HasPathSum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return dfs(root,targetSum);
    }

    private boolean dfs(TreeNode node,int remaining){
        if(node == null) return false;
        if(node.left == null && node.right == null && node.val == remaining){
            return true;
        }

        remaining -= node.val;
        return dfs(node.right,remaining) || dfs(node.left,remaining);
    }
}