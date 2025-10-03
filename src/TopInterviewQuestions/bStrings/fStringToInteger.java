package TopInterviewQuestions.bStrings;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/127/strings/884/">String to Integer (atoi)</a>
 */
public class fStringToInteger {
    public int myAtoi(String s) {
        int number = 0;
        int sign = 1;
        int i = 0;
        char c;
        if (s.isEmpty()) {
            return number;
        }

        while (!((c = s.charAt(i)) >= '0' && c <= '9')) {
            i++;
            if (i == s.length()) {
                return number;
            }
            if (c == '-' || c == '+') {
                if (c == '-') {
                    sign = -1;
                }
                break;
            } else if (c != ' ') {
                return number;
            }
        }
        while ((c = s.charAt(i)) >= '0' && c <= '9') {
            int newNumber = number * 10 + (c - '0');
            if (newNumber != 0) {
                if ((newNumber - (c - '0')) / 10 != number || newNumber < 0) {
                    return sign == -1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                }
                number = newNumber;
            }
            i++;
            if (i == s.length()) {
                break;
            }
        }
        return sign * number;
    }
}
