package org.fulfillrouter.leetcode.demo.tree.todo.dfs;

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

public class LowestCommonAncestorofABinaryTree {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return dfs(root,p,q);
    }

    // children node gives back the result
    private TreeNode dfs(TreeNode node,TreeNode p, TreeNode q){
        if(node == null) return null;
        if(node == p || node == q) return node;  // if node is p or q, return node
        TreeNode left = dfs(node.left, p, q);
        TreeNode right = dfs(node.right, p, q);
        if(left != null && right != null) return node;
        if(left != null) return left;
        return right;
    }
}