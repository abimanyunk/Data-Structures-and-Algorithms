class Solution {
    public int removeElement(int[] nums, int val) {
        int length = nums.length;
        int index = 0;
        while (index < length) {
            if (nums[index] == val) {
                // Close the gap by moving every later active value one slot left.
                for (int j = index + 1; j < length; j++) {
                    nums[j - 1] = nums[j];
                }
                length--;
                // Check index again because a new value now occupies this slot.
            } else {
                index++;
            }
        }
        return length;
    }
}
