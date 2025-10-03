package TopInterviewQuestions.dTrees;

import java.util.ArrayDeque;
import java.util.Map;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/94/trees/555/">Maximum Depth of Binary Tree</a>
 */
public class aMaximumDepthOfBinaryTree {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        ArrayDeque<Map.Entry<TreeNode, Integer>> stack = new ArrayDeque<>();
        stack.add(Map.entry(root, 1));
        int res = 0;
        while (!stack.isEmpty()) {
            Map.Entry<TreeNode, Integer> node = stack.pollLast();
            res = Math.max(res, node.getValue());
            if (node.getKey().left != null) {
                stack.add(Map.entry(node.getKey().left, node.getValue() + 1));
            }
            if (node.getKey().right != null) {
                stack.add(Map.entry(node.getKey().right, node.getValue() + 1));
            }
        }
        return res;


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
