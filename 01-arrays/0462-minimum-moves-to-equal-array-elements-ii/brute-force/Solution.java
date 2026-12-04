class Solution {
    public int minMoves2(int[] nums) {
        long best = Long.MAX_VALUE;
        for (int target : nums) {
            long moves = 0;
            // Add distances to one candidate target.
            for (int value : nums) moves += Math.abs((long) value - target);
            best = Math.min(best, moves);
        }
        return (int) best;
    }
}
