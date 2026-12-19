package org.fulfillrouter.leetcode.demo.tree.todo.bst;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

// failed： inorder -> keep track of the previous node
public class GetMinimumDifference {
    int minGap = Integer.MAX_VALUE;
    Integer prev = null;

    public int getMinimumDifference(TreeNode root) {
        dfs(root);
        return minGap;
    }

    private void dfs(TreeNode node) {
        if (node == null) return;
        dfs(node.left);

        if (prev != null) {
            minGap = Math.min(minGap, node.val - prev);
        }
        prev = node.val;

        dfs(node.right);
    }
}