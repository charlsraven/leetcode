package TopInterviewQuestions.aArray;

import java.util.Arrays;

/**
 * <a href="http://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/674/">Intersection of Two Arrays II</a>
 */
public class fIntersectionOfTwoArraysII {
    public int[] intersect(int[] nums1, int[] nums2) {
        int index = 0;
        if (nums1.length < nums2.length) {
            for (int i = 0; i < nums1.length; i++) {
                for (int j = 0; j < nums2.length; j++) {
                    if (nums2[j] == nums1[i]) {
                        nums1[index++] = nums1[i];
                        nums2[j] = -1;
                        break;
                    }
                }
            }
            return Arrays.copyOfRange(nums1, 0, index);
        } else {
            for (int i = 0; i < nums2.length; i++) {
                for (int j = 0; j < nums1.length; j++) {
                    if (nums1[j] == nums2[i]) {
                        nums2[index++] = nums2[i];
                        nums1[j] = -1;
                        break;
                    }
                }
            }
            return Arrays.copyOfRange(nums2, 0, index);
        }
    }
}
