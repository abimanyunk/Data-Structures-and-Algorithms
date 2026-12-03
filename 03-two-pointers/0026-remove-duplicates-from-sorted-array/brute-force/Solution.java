class Solution {
    public int removeDuplicates(int[] nums) {
        // First collect one value from each group in a separate buffer.
        int[] distinct = new int[nums.length];
        int count = 0;
        for (int value : nums) {
            if (count == 0 || distinct[count - 1] != value) {
                distinct[count++] = value;
            }
        }
        // The caller checks the original array, so copy our answer back.
        for (int i = 0; i < count; i++) {
            nums[i] = distinct[i];
        }
        return count;
    }
}
