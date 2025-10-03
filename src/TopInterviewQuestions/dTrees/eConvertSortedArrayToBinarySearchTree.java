package TopInterviewQuestions.dTrees;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/94/trees/631/">Convert Sorted Array to Binary Search Tree</a>
 */
public class eConvertSortedArrayToBinarySearchTree {
    public TreeNode sortedArrayToBST(int[] nums) {
        return helper(0, nums.length - 1, nums);
    }

    public TreeNode helper(int l, int r, int[] nums) {
        if (l > r) {
            return null;
        }
        int m = (l + r) / 2;
        TreeNode root = new TreeNode(nums[m]);
        root.left = helper(l, m - 1, nums);
        root.right = helper(m + 1, r, nums);
        return root;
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
