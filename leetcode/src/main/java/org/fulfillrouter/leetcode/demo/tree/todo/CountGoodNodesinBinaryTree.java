package org.fulfillrouter.leetcode.demo.tree.todo;


// faild-> I am not sure what the operations done to the root node
public class CountGoodNodesinBinaryTree {
    public int goodNodes(TreeNode root) {
        return dfs(root,Integer.MIN_VALUE);
    }

    // failed, start from the root, every node returns its goods nodes and then add up its subtrees' goods nodes, and then return to its parent node
    private int dfs(TreeNode node, int maxNumberSoFar) {
        if (node == null) return 0;
        int ans = node.val >= maxNumberSoFar ? 1 : 0;
        int newMax = Math.max(maxNumberSoFar, node.val);

        return ans + dfs(node.left, newMax) + dfs(node.right, newMax);
    }
}

//  This is very ugly because if I could solve something very elegantly, why would I have to check the same condition again?
//  maybe when I was trying to resolve it, I forgot to update the maxNumberSoFar before passing it to subtrees, so I failed
class Solution22 {
    public int goodNodes(TreeNode root) {
        return dfs(root,0);
    }

    private int dfs(TreeNode node,int maxNumberSoFar){
        if(node == null) return 0;
        if(node.val >= maxNumberSoFar) maxNumberSoFar = node.val;
        int ans = dfs(node.left,maxNumberSoFar) + dfs(node.right,maxNumberSoFar);
        if(node.val >= maxNumberSoFar) ans += 1;
        return ans;
    }
}