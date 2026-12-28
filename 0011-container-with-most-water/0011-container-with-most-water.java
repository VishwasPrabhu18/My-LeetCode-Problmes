class Solution {
    public int maxArea(int[] height) {
        int start = 0;
        int end = height.length - 1;
        int maxWater = 0;

        while(start < end) {
            int minHeight = Math.min(height[start], height[end]);
            maxWater = Math.max(maxWater, minHeight * (end - start));
            
            // skipping all heights which less that minHeight
            while(start < end && height[start] <= minHeight) {
                start++;
            }
            while(start < end && height[end] <= minHeight) {
                end--;
            }
        }

        return maxWater;
    }
}