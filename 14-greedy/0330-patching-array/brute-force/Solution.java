class Solution {
    public int minPatches(int[] nums, int n) {
        // Powers of two are always enough, even if no input value is used.
        int upper = Long.SIZE - Long.numberOfLeadingZeros(n);
        return search(nums, n, 0, 0, 0, upper);
    }
    private int search(int[] nums, int target, int index, long covered, int used, int best) {
        if (used >= best) return best;
        while (index < nums.length && nums[index] <= covered + 1 && covered < target) {
            covered += nums[index++];
        }
        if (covered >= target) return used;
        // A larger patch could not represent the first uncovered amount.
        for (long patch = covered + 1; patch >= 1; patch--) {
            best = search(nums, target, index, covered + patch, used + 1, best);
            if (best == used + 1) break;
        }
        return best;
    }
}
