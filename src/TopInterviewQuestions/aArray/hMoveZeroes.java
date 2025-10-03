package TopInterviewQuestions.aArray;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/567/">Move Zeroes</a>
 */
public class hMoveZeroes {
    public void moveZeroes(int[] nums) {
        int countZero = 0;
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[index++] = nums[i];
            } else {
                countZero++;
            }
        }
        for (int i = 0; i < countZero; i++) {
            nums[nums.length - 1 - i] = 0;
        }
    }
}
