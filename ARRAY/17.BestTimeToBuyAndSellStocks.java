class Solution {
    public int maxProfit(int[] prices) {
        int n= prices.length;
        int day = prices[0];
        int profit = 0;
        for(int i=1;i<n;i++)
        {
            if(prices[i]<day)
            {
                day = prices[i];
            }
            else
            {
                profit = Math.max(profit,prices[i]-day);
            }
        }
        return profit;
    }
}
