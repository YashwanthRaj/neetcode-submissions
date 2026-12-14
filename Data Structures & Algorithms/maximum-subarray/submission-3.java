class Solution {
    public int maxSubArray(int[] nums) {

        int currentMax = nums[0];
        int max = nums[0];

        for(int i = 1; i < nums.length; i++){
            int number = nums[i];

            if(currentMax + number > number){
                currentMax = currentMax + number;
            } else {
                currentMax = number;
            }

            if(max < currentMax){
                max = currentMax;
            }
        }

        return max;
        
    }
}
