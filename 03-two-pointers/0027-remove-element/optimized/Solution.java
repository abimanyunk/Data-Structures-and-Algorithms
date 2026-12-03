class Solution {
    public int removeElement(int[] nums, int val) {
        int index = 0;
        int end = nums.length;
        while (index < end) {
            if (nums[index] == val) {
                // Order is flexible. Fill the slot from the end of the active range.
                end--;
                nums[index] = nums[end];
                // The replacement may equal val too. Leave index where it is.
            } else {
                index++;
            }
        }
        return end;
    }
}
