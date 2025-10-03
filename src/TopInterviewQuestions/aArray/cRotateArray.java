package TopInterviewQuestions.aArray;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/646/">Rotate Array</a>
 */
public class cRotateArray {
    public void rotate(int[] nums, int k) {
        if (nums.length == 1) {
            return;
        }
        k %= nums.length;
        for (int i = 0; i < nums.length / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - 1 - i];
            nums[nums.length - 1 - i] = temp;
        }
        for (int i = 0; i < k / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[k - 1 - i];
            nums[k - 1 - i] = temp;
        }
        int count = 0;
        for (int i = k; i < (k + nums.length) / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - 1 - count];
            nums[nums.length - 1 - count] = temp;
            count++;
        }
    }
}
