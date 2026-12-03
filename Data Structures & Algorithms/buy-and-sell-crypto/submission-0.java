class Solution {
    public int maxProfit(int[] prices) {

        int maxProfit = 0;

        for(int i=0; i< prices.length; i++){
            for(int j=i; j< prices.length ; j++){
                int profit = prices[j] - prices[i];
                if(profit > 0){
                    maxProfit = Math.max(maxProfit, profit);
                }                

            }
        }

        return maxProfit;
        
    }
}
