class NumArray {
    private final int[] values;
    public NumArray(int[] nums) {
        values = nums.clone();
    }
    public int sumRange(int left, int right) {
        int sum = 0;
        // Both ends refer to real entries and must be included.
        for (int i = left; i <= right; i++) sum += values[i];
        return sum;
    }
}
