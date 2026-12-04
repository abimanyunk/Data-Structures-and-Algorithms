class Solution {
    public int minPatches(int[] nums, int n) {
        long covered = 0;
        int index = 0, patches = 0;
        while (covered < n) {
            long gap = covered + 1;
            if (index < nums.length && nums[index] <= gap) {
                covered += nums[index++];
            } else {
                // This is the largest patch that closes the current gap.
                covered += gap;
                patches++;
            }
        }
        return patches;
    }
}
