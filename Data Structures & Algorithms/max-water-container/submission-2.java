class Solution {
    public int maxArea(int[] heights) {
        
        int maxArea = 0, left = 0, right = heights.length - 1;

        while(left < right) {
            int containerHeight = 0, containerWidth = 0;

            containerWidth = Math.min(heights[left], heights[right]);
            containerHeight = right - left;

            int containerArea = containerHeight * containerWidth;

            maxArea = Math.max(maxArea, containerArea);

            if(heights[left] < heights[right]) {
                left++;
            }

            else {
                right--;
            }

        }
        return maxArea;
    }
}