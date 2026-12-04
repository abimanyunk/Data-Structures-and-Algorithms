class Solution {
    public void moveZeroes(int[] nums) {
        int end = nums.length;
        int i = 0;
        while (i < end) {
            if (nums[i] == 0) {
                // Slide later active values left without changing their order.
                for (int j = i + 1; j < end; j++) nums[j - 1] = nums[j];
                nums[--end] = 0;
            } else {
                i++;
            }
        }
    }
}
