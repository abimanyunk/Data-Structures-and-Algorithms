class Solution {
    public int maxArea(int[] height) {
        int best = 0;
        // Any two distinct lines can be the walls. Consider each pair once.
        for (int left = 0; left < height.length - 1; left++) {
            for (int right = left + 1; right < height.length; right++) {
                // Water spills over the shorter wall.
                int waterHeight = Math.min(height[left], height[right]);
                int width = right - left;
                best = Math.max(best, waterHeight * width);
            }
        }
        return best;
    }
}
