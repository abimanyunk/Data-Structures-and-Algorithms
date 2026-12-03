class Solution {
    public int maxArea(int[] height) {
        int start = 0, end = height.length - 1,area = height.length - 1, max = 0;

        while(start <= end)
        {
            if(height[start] < height[end])
            {
                max = (height[start] * area > max)?height[start] * area:max;
                start += 1;
                area -= 1;
            }
            else
            {
                max = (height[end] * area > max)?height[end] * area:max;
                end -= 1;
                area -= 1;
            }
        }
        return max;
    }
}