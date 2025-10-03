package TopInterviewQuestions.aArray;

/**
 * <a href="https://leetcode.com/explore/interview/card/top-interview-questions-easy/92/array/564/">Best Time to Buy and Sell Stock II</a>
 */
public class bBestTimeToBuyAndSellStockII {
    public int maxProfit(int[] prices) {
        if(prices.length <= 1) {
            return 0;
        }
        int profit=0;
        for(int i=1; i<prices.length; i++) {
            profit += Math.max(0, prices[i]-prices[i-1]);
        }
        return profit;
    }
}
