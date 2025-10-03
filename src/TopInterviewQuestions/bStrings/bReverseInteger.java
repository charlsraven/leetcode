package TopInterviewQuestions.bStrings;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/127/strings/880/">Reverse Integer</a>
 */
public class bReverseInteger {
    public int reverse(int x) {
        if (x == 0) {
            return 0;
        }
        while (x % 10 == 0) {
            x /= 10;
        }
        char[] digits = String.valueOf(x).toCharArray();
        char[] max = String.valueOf(x > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE).toCharArray();
        boolean more = max.length <= digits.length;
        if (x > 0) {
            for (int i = 0; i < digits.length / 2; i++) {
                if (more && digits[digits.length - 1 - i] > max[i]) {
                    return 0;
                } else if (digits[digits.length - 1 - i] < max[i]) {
                    more = false;
                }

                char temp = digits[i];
                digits[i] = digits[digits.length - 1 - i];
                digits[digits.length - 1 - i] = temp;
            }
        } else {
            for (int i = 1; i <= digits.length / 2; i++) {
                if (more && digits[digits.length - i] > max[i]) {
                    return 0;
                } else if (digits[digits.length - i] < max[i]) {
                    more = false;
                }
                char temp = digits[i];
                digits[i] = digits[digits.length - i];
                digits[digits.length - i] = temp;
            }
        }
        if (more) {
            for (int i = digits.length / 2; i < digits.length; i++) {
                if (digits[i] > max[i]) {
                    return 0;
                } else if (digits[i] < max[i]) {
                    break;
                }
            }
        }
        return Integer.parseInt(String.valueOf(digits));
    }
}
