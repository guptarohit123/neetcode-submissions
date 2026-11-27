class Solution {
    public int maxArea(int[] heights) {
        if(heights == null || heights.length == 0) {
            return 0;
        }
        int maxArea = 0;
        int left = 0; 
        int right = heights.length - 1;

        while(left < right) {
            int currArea = Math.min(heights[left] , heights[right]) * (right - left);
            maxArea = Math.max(maxArea , currArea);
            if(heights[left] <= heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
