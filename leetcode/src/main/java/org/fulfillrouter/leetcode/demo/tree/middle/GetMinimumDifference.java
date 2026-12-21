package org.fulfillrouter.leetcode.demo.tree.middle;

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

// failed：  Integer prev = null; not int prev = 0; because it should only calculate when prev has value
public class GetMinimumDifference {
    int gap = Integer.MAX_VALUE;
    Integer prev = null;
    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return gap;
    }

    private void inorder(TreeNode node){
        if(node == null) return;
        inorder(node.left);
        if(prev != null){
            gap = Math.min(gap,node.val - prev);
        }
        prev = node.val;
        inorder(node.right);
    }
}