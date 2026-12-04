class Solution {
    public int findMaximizedCapital(int k, int capital, int[] profits, int[] requirements) {
        boolean[] used = new boolean[profits.length];
        for (int pick = 0; pick < k; pick++) {
            int best = -1;
            // Search all remaining projects for the best available profit.
            for (int i = 0; i < profits.length; i++) {
                if (!used[i] && requirements[i] <= capital
                        && (best < 0 || profits[i] > profits[best])) best = i;
            }
            if (best < 0) break;
            used[best] = true;
            capital += profits[best];
        }
        return capital;
    }
}
