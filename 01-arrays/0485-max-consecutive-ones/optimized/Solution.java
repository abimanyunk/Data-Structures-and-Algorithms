class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int current = 0, best = 0;
        for (int value : nums) {
            // A zero ends the run that was in progress.
            current = value == 0 ? 0 : current + 1;
            best = Math.max(best, current);
        }
        return best;
    }
}
