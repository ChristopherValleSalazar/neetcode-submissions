class Solution {
    public int trap(int[] height) {
        int n = height.length - 1;

        int right = n, left = 0, leftMax = 0, rightMax = 0, totalWater = 0;

        while(left <= right) {

            if(height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                totalWater += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                totalWater += rightMax - height[right];
                right--;
            }
        }

        return totalWater;
    
    }
}
