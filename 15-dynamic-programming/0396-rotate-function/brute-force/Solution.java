class Solution {
    public int maxRotateFunction(int[] nums) {
        long best = Long.MIN_VALUE;
        int n = nums.length;
        for (int shift = 0; shift < n; shift++) {
            long score = 0;
            for (int i = 0; i < n; i++) {
                // This is the original position that lands at i after a right shift.
                score += (long) i * nums[(i - shift + n) % n];
            }
            best = Math.max(best, score);
        }
        return (int) best;
    }
}
