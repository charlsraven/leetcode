package TopInterviewQuestions.aArray;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/727/">Remove Duplicates from Sorted Array</a>
 */
public class aRemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        int index = 0; //указатель на уникальные
        for (int i = 1; i < nums.length; i++) { //ведуший указатель
            if (nums[i] != nums[index]) {
                index++;
                nums[index] = nums[i];
            }
        }
        return ++index;
    }
}
