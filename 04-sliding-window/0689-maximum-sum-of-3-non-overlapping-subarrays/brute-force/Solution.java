class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int[] sums = new int[nums.length - k + 1];
        int rolling = 0;
        for (int i = 0; i < nums.length; i++) {
            rolling += nums[i];
            if (i >= k) rolling -= nums[i - k];
            if (i >= k - 1) sums[i - k + 1] = rolling;
        }
        int best = Integer.MIN_VALUE;
        int[] answer = new int[3];
        for (int a = 0; a + 2 * k < sums.length; a++) {
            for (int b = a + k; b + k < sums.length; b++) {
                for (int c = b + k; c < sums.length; c++) {
                    int total = sums[a] + sums[b] + sums[c];
                    // Loop order visits the lexicographically smallest tied start first.
                    if (total > best) {
                        best = total;
                        answer = new int[]{a, b, c};
                    }
                }
            }
        }
        return answer;
    }
}
