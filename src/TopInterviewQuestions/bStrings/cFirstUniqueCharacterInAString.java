package TopInterviewQuestions.bStrings;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/127/strings/881/">First Unique Character in a String</a>
 */
public class cFirstUniqueCharacterInAString {
    public int firstUniqChar(String s) {
        //в англ алфавите 26 букв
        int[] indexes = new int[26];
        Arrays.fill(indexes, -2);
        //-2 never occurred
        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';
            if (indexes[letter] == -2) {
                //i occurred once
                indexes[letter] = i;
            } else {
                //-1 occurred more than once
                indexes[letter] = -1;
            }
        }
        //first non-rep so min index
        int min = Integer.MAX_VALUE;
        for (int index : indexes) {
            if (index >= 0 && index < min) {
                min = index;
            }
        }
        return min == Integer.MAX_VALUE ? -1 : min;
    }
}
