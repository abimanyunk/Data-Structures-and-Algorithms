class Solution {
    public void rotate(int[] nums, int k) {
        for (int step = k % nums.length; step > 0; step--) {
            int last = nums[nums.length - 1];
            // Walk backward so each original value survives until it is moved.
            for (int i = nums.length - 1; i > 0; i--) nums[i] = nums[i - 1];
            nums[0] = last;
        }
    }
}
