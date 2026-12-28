class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int len = nums.length;

        int[] result = new int[len];

        int[] preffix = new int[len];
        preffix[0] = 1;

        int[] suffix = new int[len];
        suffix[len - 1] = 1;

        //preffix loop, multiplying everything to the left of self
        for(int i = 1; i <= len - 1; i++) {
            preffix[i] = preffix[i - 1] * nums[i - 1];
        }

        //suffix loop, multiplying everything to the right of self
        for(int i = len - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }

        for(int i = 0; i < len; i++) {
            result[i] = preffix[i] * suffix[i];
        }

        return result;



    }
}  
