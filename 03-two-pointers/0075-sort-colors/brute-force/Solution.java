class Solution {
    public void sortColors(int[] nums) {
        int[] count = new int[3];
        for (int color : nums) count[color]++;
        int write = 0;
        // Rebuild the array in the only allowed color order.
        for (int color = 0; color < count.length; color++) {
            for (int i = 0; i < count[color]; i++) nums[write++] = color;
        }
    }
}
