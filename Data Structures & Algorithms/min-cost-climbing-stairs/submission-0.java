class Solution {
    public int minCostClimbingStairs(int[] cost) {
        if(cost.length == 1){
            return cost[0];
        }
        if(cost.length == 2){
            return Math.min(cost[0],cost[1]);
        }

        int firstStep = cost[0];
        int secondStep = cost[1];

        for(int i = 2; i < cost.length ; i++){
            int temp = secondStep;
            secondStep = Math.min(firstStep,secondStep) + cost[i];
            firstStep = temp;
        }

        return Math.min(firstStep,secondStep);
    }
}
