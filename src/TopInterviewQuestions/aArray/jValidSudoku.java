package TopInterviewQuestions.aArray;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/769/">Valid Sudoku</a>
 */
public class jValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            int[] nums = new int[10];
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    int num = Integer.parseInt(String.valueOf(board[i][j]));
                    if (nums[num] != 0) {
                        return false;
                    }
                    nums[num]++;
                }
            }
        }
        for (int i = 0; i < 9; i++) {
            int[] nums = new int[10];
            for (int j = 0; j < 9; j++) {
                if (board[j][i] != '.') {
                    int num = Integer.parseInt(String.valueOf(board[j][i]));
                    if (nums[num] != 0) {
                        return false;
                    }
                    nums[num]++;
                }
            }
        }
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                int[] nums = new int[10];
                for (int k = i; k < i + 3; k++) {
                    for (int l = j; l < j + 3; l++) {
                        if (board[k][l] != '.') {
                            int num = Integer.parseInt(String.valueOf(board[k][l]));
                            if (nums[num] != 0) {
                                return false;
                            }
                            nums[num]++;
                        }
                    }
                }
            }
        }
        return true;
    }
}
