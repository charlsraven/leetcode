package TopInterviewQuestions.bStrings;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/127/strings/885/"> Implement strStr()</a>
 */
public class gImplementStrStr {
    public int strStr(String haystack, String needle) {
        //needle точно должна быть меньше или равна по длине
        if (needle.length() > haystack.length()) {
            return -1;
        }
        int j = 0;
        for (int i = 0; i < haystack.length(); i++) {
            int index = i;
            //каждая буква может быть началом
            while (haystack.charAt(index) == needle.charAt(j)) {
                j++;
                index++;
                //достигли конца needle
                if (j == needle.length()) {
                    return i;
                }
                //вышли за пределы haystack, значит точно не нашли слово внутри
                if (index == haystack.length()) {
                    return -1;
                }
            }
            //обнуляем индекс для needle после неудачной попытки обхода
            j = 0;
        }
        return -1;
    }
}
