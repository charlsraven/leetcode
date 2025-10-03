package TopInterviewQuestions.aArray;

import java.util.HashMap;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/546/">Two Sum</a>
 */
public class iTwoSum {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(target - nums[0], 0);
        for (int i = 1; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                return new int[]{map.get(nums[i]), i};
            } else {
                map.put(target - nums[i], i);
            }
        }
        return new int[2];
    }
}
