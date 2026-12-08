class Solution {
    public int maxProfit(int[] prices) {
        int left = 0, best = 0;

        for(int i = 1; i < prices.length; i++) {
            
            if(prices[left] > prices[i]) {
                left = i;
            }

            best = Math.max(best, (prices[i] - prices[left]));
            System.out.println("left " + left + " right " + i + " total " + (prices[i] - prices[left]));
        }

        return best;


    }
}
