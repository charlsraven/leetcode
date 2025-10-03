package TopInterviewQuestions.eSortingAndSearching;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/96/sorting-and-searching/774/">First Bad Version</a>
 */
public class bFirstBadVersion {

    public int firstBadVersion(int n) {
        if (n < 2) {
            return n;
        }
        int low = 1;
        int high = n;
        while (low < high) {
            int mid = (high - low) / 2 + low;
            if (!isBadVersion(mid)) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    /* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */
    boolean isBadVersion(int version) {
        return false;
    }

}
