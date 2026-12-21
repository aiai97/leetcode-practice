package org.fulfillrouter.leetcode.demo.tree.todo.bst;

import org.fulfillrouter.leetcode.demo.tree.middle.TreeNode;

// failed -> no need to do operations for every node-> global res is fine based on conditions
public class KthSmallest {
    int count = 0;
    int res = 0;
    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return res;
    }

    private void inorder(TreeNode node, int k) {
        if (node == null) return;

        inorder(node.left, k);

        count++;

        if(count == k){
            res = node.val;
            return;
        }
        inorder(node.right, k);
    }
}