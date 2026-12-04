class Solution {
    public int removeDuplicates(int[] nums) {
        int[] source = nums.clone();
        int write = 0, copies = 0;
        for (int read = 0; read < source.length; read++) {
            // A new run restarts the per-value count.
            if (read == 0 || source[read] != source[read - 1]) copies = 0;
            if (++copies <= 2) nums[write++] = source[read];
        }
        return write;
    }
}
