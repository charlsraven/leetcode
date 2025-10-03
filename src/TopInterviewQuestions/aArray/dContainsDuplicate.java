package TopInterviewQuestions.aArray;

import java.util.HashSet;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/578/">Contains Duplicate</a>
 */
public class dContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i : nums) {
            if (!set.add(i)) {
                return true;
            }
        }
        return false;
    }
}
