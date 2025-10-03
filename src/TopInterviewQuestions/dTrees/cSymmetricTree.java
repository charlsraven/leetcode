package TopInterviewQuestions.dTrees;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/94/trees/627/">Symmetric Tree</a>
 */
public class cSymmetricTree {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return mirroredEquals(root.left, root.right);
    }

    private boolean mirroredEquals(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }
        if (left != null && right != null && left.val == right.val) {
            return mirroredEquals(left.right, right.left)
                    && mirroredEquals(left.left, right.right);
        }
        return false;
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
