class Solution {
    public int maxProfit(int[] prices) {
        
        int left = 0;
        int maxProfit = 0;

        for(int i = 0; i < prices.length; i++) {

            if(prices[left] > prices[i]) {
                left = i;
            }

            maxProfit = Math.max(maxProfit, prices[i] - prices[left]);
        }

        return maxProfit;

    }
}
