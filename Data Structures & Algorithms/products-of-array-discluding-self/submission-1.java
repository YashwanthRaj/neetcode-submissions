class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] postfix = new int[nums.length];
        int[] output = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            if(i == 0){
                prefix[i] = nums[i];
                continue;
            }

            prefix[i] = prefix[i-1] * nums[i];
        }

        for(int j = nums.length-1; j >= 0; j--){
            if(j == nums.length-1){
                postfix[j] = nums[j];
                continue;
            }

            postfix[j] = postfix[j+1] * nums[j];
        }

        for(int i = 0; i < nums.length; i++){
            int prefixValue;
            int postfixValue;

            if(i == 0){
                prefixValue = 1;
            } else {
                prefixValue = prefix[i-1];
            }

            if(i == nums.length-1){
                postfixValue = 1;
            } else {
                postfixValue = postfix[i+1];
            }

            output[i] = prefixValue * postfixValue;
        }

        return output;
        
    }
}  
