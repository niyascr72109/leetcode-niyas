// Last updated: 12/7/2026, 3:22:53 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3        if(prices == null || prices.length <= 1) return 0;
4        int minBuy = prices[0];
5        int profit = 0;
6        for(int i = 1; i < prices.length; i++) {
7            minBuy = Math.min(minBuy, prices[i]);
8            profit = Math.max(profit, prices[i] - minBuy);
9        }
10        return profit;   
11    }
12}