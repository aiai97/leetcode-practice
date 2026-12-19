//package com.leslie.demo.tree.bfs;
//
//
//import javax.swing.tree.TreeNode;
//import java.util.ArrayList;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.Queue;
//
//// easy, I am optimzing my previous solution
//public class FindLargestValueinEachTreeRow {
//    public List<Integer> largestValues(TreeNode root) {
//        if(root == null) return new ArrayList<>();
//        Queue<TreeNode> q = new LinkedList();
//        q.add(root);
//
//        List<Integer> res = new ArrayList();
//        while(!q.isEmpty()){
//            int levelSize = q.size();
//            int max = Integer.MIN_VALUE;
//            for(int i = 0; i < levelSize;i++){
//                TreeNode node = q.poll();
//                max = Math.max(max,node.val);
//                if(node.left != null) q.add(node.left);
//                if(node.right != null) q.add(node.right);
//            }
//            res.add(max); // here
//        }
//        return res;
//    }
//}