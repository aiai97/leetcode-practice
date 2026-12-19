package org.fulfillrouter.leetcode.demo.tree.done;


import java.util.Stack;

public class MaximumDepthofBinaryTree {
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
//https://leetcode.com/problems/maximum-depth-of-binary-tree/description/
    // passed -> no need to do it again
    // I am so happy because I can solve it without looking at the answers
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        this.val = val;
    }
    TreeNode(int val, TreeNode left, TreeNode right){
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

// easy
class Solution {
    public int maxDepth(TreeNode root) {
        return dfs(root);
    }

    private int dfs(TreeNode node){
        if(node == null) return 0;
        return Math.max(dfs(node.right),dfs(node.left))+1;
    }
}


class Pair {
    TreeNode node;
    int depth;
    Pair(TreeNode node, int depth) {
        this.node = node;
        this.depth = depth;
    }
}
// passed -> no need to do it again
class MaximumDepthofBinaryTreeStackSolution {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Stack<Pair> stack = new Stack<>();
        stack.push(new Pair(root, 1));
        int maxDepth = 0;
        while (!stack.empty()) {
            Pair pair = stack.pop();
            TreeNode node = pair.node;
            int depth = pair.depth;
            maxDepth = Math.max(maxDepth,depth);
            if (node.left != null) {
                stack.push(new Pair(node.left, depth+1));
            }
            if (node.right != null) {
                stack.push(new Pair(node.right, depth+1));
            }
        }

        return maxDepth;
    }
}