class Solution {
    public int majorityElement(int[] nums) {
        for (int candidate : nums) {
            int count = 0;
            // Count this candidate across the entire array.
            for (int value : nums) if (value == candidate) count++;
            if (count > nums.length / 2) return candidate;
        }
        throw new IllegalArgumentException("No majority");
    }
}
