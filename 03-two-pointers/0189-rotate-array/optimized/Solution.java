class Solution {
    public void rotate(int[] nums, int k) {
        int shift = k % nums.length;
        if (shift == 0) return;
        // Whole reversal exchanges the two groups but reverses each one.
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, shift - 1);
        reverse(nums, shift, nums.length - 1);
    }
    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int saved = nums[left];
            nums[left++] = nums[right];
            nums[right--] = saved;
        }
    }
}
