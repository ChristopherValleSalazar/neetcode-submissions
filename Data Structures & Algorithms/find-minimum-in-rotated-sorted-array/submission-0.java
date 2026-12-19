class Solution {
    public int findMin(int[] nums) {
        
        int left = 0, right = nums.length - 1;
        int smallest = 0;

        while(left < right) {
            int middle = (left + right) / 2;

            if(nums[middle] > nums[right]) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return nums[left];

    }
}
