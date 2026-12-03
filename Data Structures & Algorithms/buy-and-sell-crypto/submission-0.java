class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int profit = 0, maxPrice = 0;

        for (int i = n - 1; i >= 0; i--) {
            profit = Math.max(profit, maxPrice - prices[i]);
            maxPrice = Math.max(maxPrice, prices[i]);
        }

        return profit;
    }
}
