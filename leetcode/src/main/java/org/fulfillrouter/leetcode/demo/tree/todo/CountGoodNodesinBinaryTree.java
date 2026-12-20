package org.fulfillrouter.leetcode.demo.tree.todo;


// faild-> I am not sure what the operations done to the root node
public class CountGoodNodesinBinaryTree {
        public int goodNodes(TreeNode root) {
            return dfs(root,Integer.MIN_VALUE);
        }

        private int dfs(TreeNode node,int max){
            if(node == null) return 0;
            int count = 0;
            if(node.val >= max){
                count++;
                max = node.val;
            }

            return dfs(node.left,max) +dfs(node.right,max) + count;
        }
    }