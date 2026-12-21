package org.fulfillrouter.leetcode.demo.tree.done.bst;


// boundary cannot be compared unless makes it larger
public class IsValidBST {
    public boolean isValidBST(TreeNode root) {
        return dfs(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }

    public boolean dfs(TreeNode node, long min, long max){
        if(node == null) return true;
        if(min >= node.val || max <= node.val) return false;
        return dfs(node.left,min,node.val) && dfs(node.right,node.val,max);
    }
}