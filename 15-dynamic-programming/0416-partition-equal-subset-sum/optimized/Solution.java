class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int value : nums) total += value;
        if (total % 2 != 0) return false;
        int target = total / 2;
        boolean[] reachable = new boolean[target + 1];
        reachable[0] = true;
        for (int value : nums) {
            // Read only old entries for this value by scanning backward.
            for (int sum = target; sum >= value; sum--) {
                reachable[sum] |= reachable[sum - value];
            }
            if (reachable[target]) return true;
        }
        return false;
    }
}
