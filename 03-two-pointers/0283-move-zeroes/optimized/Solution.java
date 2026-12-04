class Solution {
    public void moveZeroes(int[] nums) {
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] == 0) continue;
            if (write != read) nums[write] = nums[read];
            write++;
        }
        // All surviving items are now before write.
        while (write < nums.length) nums[write++] = 0;
    }
}
