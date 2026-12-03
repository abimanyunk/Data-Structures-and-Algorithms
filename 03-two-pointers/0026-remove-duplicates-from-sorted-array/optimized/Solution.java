class Solution {
    public int removeDuplicates(int[] nums) {
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            int value = nums[read];
            // The previous written value is the last distinct value we kept.
            if (write == 0 || nums[write - 1] != value) {
                nums[write] = value;
                write++;
            }
        }
        return write;
    }
}
