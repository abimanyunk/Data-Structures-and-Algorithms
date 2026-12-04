class Solution {
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low++, mid++);
            } else if (nums[mid] == 2) {
                // The element swapped in from the right has not been classified.
                swap(nums, mid, high--);
            } else {
                mid++;
            }
        }
    }
    private void swap(int[] nums, int a, int b) {
        int saved = nums[a];
        nums[a] = nums[b];
        nums[b] = saved;
    }
}
