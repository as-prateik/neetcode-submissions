class Solution {
    private int rob_helper(int[] nums,int start,int end){
        int firstHouse = nums[start];
        int secondHouse = Math.max(firstHouse,nums[start+1]);

        for(int i = start+2 ; i < end;i++){
            int temp = firstHouse + nums[i];
            int curr = Math.max(secondHouse, temp);
            firstHouse = secondHouse;
            secondHouse = curr;
        }

        return secondHouse;
    }
    public int rob(int[] nums) {
        int len = nums.length;
        if (len == 1) {
            return nums[0];
        }
        if (len == 2) {
            return Math.max(nums[0], nums[1]);
        }
        if (len == 3) {
            return Math.max(Math.max(nums[0], nums[1]), nums[2]);
        }

        return Math.max(rob_helper(nums,0,len-1),rob_helper(nums,1,len));
    }
}
