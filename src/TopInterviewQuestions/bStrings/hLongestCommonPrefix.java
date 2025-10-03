package TopInterviewQuestions.bStrings;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/127/strings/887/">Longest Common Prefix</a>
 */
public class hLongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder prefix = new StringBuilder();
        for (int i = 0; i < strs[0].length(); i++) {
            prefix.append(strs[0].charAt(i));
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != strs[0].charAt(i)) {
                    return prefix.deleteCharAt(prefix.length() - 1).toString();
                }
            }
        }
        return prefix.isEmpty() ? "" : prefix.toString();
    }
}
