class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int currentwindowsum = 0;
        int maxprofit_a_t = Integer.MIN_VALUE;
        
        for(int right = 0;  right < prices.length; right++ ){
            int buyday = prices[left];
            int sellday = prices[right];
           int profit =   sellday - buyday;
            
                if(profit >  maxprofit_a_t ){
                     maxprofit_a_t = profit;
                }

                if (sellday < buyday) {
                left = right; 
            }

            }
        return maxprofit_a_t;}}


