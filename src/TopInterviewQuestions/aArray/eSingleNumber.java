package TopInterviewQuestions.aArray;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/549/">Single Number</a>
 */
public class eSingleNumber {
    public int singleNumber(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        int ans = 0;
        //XOR operation with 0 gives the same number
        //XOR operation with same number gives 0
        for (int num : nums) {
            ans ^= num;
        }
        return ans;
    }
}
