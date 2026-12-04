class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int single = 0, middle = 0, third = 0;
        for (int i = 0; i < k; i++) {
            single += nums[i];
            middle += nums[i + k];
            third += nums[i + 2 * k];
        }
        int bestSingle = Integer.MIN_VALUE, bestPair = Integer.MIN_VALUE, best = Integer.MIN_VALUE;
        int bestA = 0, pairA = 0, pairB = 0;
        int[] answer = new int[3];
        for (int a = 0; a + 3 * k <= nums.length; a++) {
            int b = a + k, c = b + k;
            if (single > bestSingle) {
                bestSingle = single;
                bestA = a;
            }
            if (bestSingle + middle > bestPair) {
                bestPair = bestSingle + middle;
                pairA = bestA;
                pairB = b;
            }
            if (bestPair + third > best) {
                best = bestPair + third;
                answer[0] = pairA;
                answer[1] = pairB;
                answer[2] = c;
            }
            // Advance all three aligned windows by one starting position.
            if (c + k < nums.length) {
                single += nums[b] - nums[a];
                middle += nums[c] - nums[b];
                third += nums[c + k] - nums[c];
            }
        }
        return answer;
    }
}
