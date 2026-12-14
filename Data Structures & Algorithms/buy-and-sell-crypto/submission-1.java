class Solution {
    public int maxProfit(int[] prices) {
        int minBuy = Integer.MAX_VALUE;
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
