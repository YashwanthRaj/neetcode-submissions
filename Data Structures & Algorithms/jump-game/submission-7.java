class Solution {
    public boolean canJump(int[] nums) {

        if(nums.length == 0){
            return false;
        }
        
        if(nums.length == 1){
            return true;
        }

        int goal = nums.length-1;
        int currentElement = goal-1;

        while(currentElement >= 0){

            for(int i = 0; i <= nums[currentElement]; i++){
                if(currentElement+i == goal){
                    goal = currentElement;
                    if(goal == 0){
                        return true;
                    }
                }
            }

            currentElement--;

        }

        return false;
    }
}
