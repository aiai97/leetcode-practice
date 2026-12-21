package org.fulfillrouter.leetcode.demo.tree.done.bst;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}

public class RangeSumBST {
    int sum;
    public int rangeSumBST(TreeNode root, int low, int high) {
        sum = 0;
        dfs(root,low,high);
        return sum;
    }

    public void dfs(TreeNode root, int low, int high){
        if(root == null) return;
        if(low <= root.val && root.val <= high){
            sum += root.val;
        }
        dfs(root.left,low,high);
        dfs(root.right,low,high);
    }
}