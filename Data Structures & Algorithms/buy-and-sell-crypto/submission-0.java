class Solution {
    public int maxProfit(int[] prices) {
        int minBuy = 101;
        int maxProfit = 0;

        for(int i:prices){
            if(i < minBuy){
                minBuy = i;
            }else{
                maxProfit = Math.max(maxProfit, i - minBuy);
            }
        }

        return maxProfit;

    }
}
