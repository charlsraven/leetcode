package TopInterviewQuestions.dTrees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/94/trees/628/">Binary Tree Level Order Traversal</a>
 */
public class dBinaryTreeLevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        List<List<Integer>> levels = new ArrayList<>();
        levels.add(List.of(root.val));

        ArrayDeque<TreeNode> q = new ArrayDeque<>();
        q.add(root);

        while (!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode temp = q.poll();
                if (temp.left != null) {
                    q.add(temp.left);
                    level.add(temp.left.val);
                }
                if (temp.right != null) {
                    q.add(temp.right);
                    level.add(temp.right.val);
                }
            }
            if (!level.isEmpty()) {
                levels.add(level);
            }
        }
        return levels;
    }

    /**
     * Definition for a binary tree node.
     */
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

}
