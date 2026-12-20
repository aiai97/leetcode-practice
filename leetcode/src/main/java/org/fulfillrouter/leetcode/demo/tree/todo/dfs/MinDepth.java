package org.fulfillrouter.leetcode.demo.tree.todo.dfs;


public class MinDepth {
        int min = Integer.MAX_VALUE;

        public int minDepth(TreeNode root) {
            if (root == null) return 0;
            dfs(root, 1);
            return min;
        }

        private void dfs(TreeNode node, int depth) {
            if (node == null) return;

            if (node.left == null && node.right == null) {
                min = Math.min(min, depth);
                return;
            }

            dfs(node.left, depth + 1);
            dfs(node.right, depth + 1);
        }
    }