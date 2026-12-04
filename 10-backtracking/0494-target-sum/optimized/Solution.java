class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int value : nums) total += value;
        if (target < -total || target > total || (total + target) % 2 != 0) return 0;
        int wanted = (total + target) / 2;
        int[] ways = new int[wanted + 1];
        ways[0] = 1;
        for (int value : nums) {
            // Read counts from before this position was available.
            for (int sum = wanted; sum >= value; sum--) ways[sum] += ways[sum - value];
        }
        return ways[wanted];
    }
}
