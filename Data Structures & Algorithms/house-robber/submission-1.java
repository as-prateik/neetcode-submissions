class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }
        if(nums.length == 2){
            return Math.max(nums[0],nums[1]);
        }

        int firstHouse = nums[0];
        int secondHouse = Math.max(nums[0],nums[1]);

        for(int i = 2; i < nums.length ; i++){
            int temp = firstHouse + nums[i];
            int curr = Math.max(secondHouse,temp);
            firstHouse = secondHouse;
            secondHouse = curr;
        }

        return Math.max(firstHouse,secondHouse);
    }
}
