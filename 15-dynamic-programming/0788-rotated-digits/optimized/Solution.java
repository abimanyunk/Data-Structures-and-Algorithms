class Solution {
    public int rotatedDigits(int n) {
        char[] bound = Integer.toString(n).toCharArray();
        Integer[][][] memo = new Integer[bound.length][2][2];
        return count(bound, 0, 0, 1, memo);
    }
    private int count(char[] bound, int position, int changed, int tight, Integer[][][] memo) {
        if (position == bound.length) return changed;
        Integer cached = memo[position][changed][tight];
        if (cached != null) return cached;
        int limit = tight == 1 ? bound[position] - '0' : 9;
        int total = 0;
        for (int digit = 0; digit <= limit; digit++) {
            if (digit == 3 || digit == 4 || digit == 7) continue;
            int nextChanged = changed;
            if (digit == 2 || digit == 5 || digit == 6 || digit == 9) nextChanged = 1;
            int nextTight = tight == 1 && digit == limit ? 1 : 0;
            // Leading zeros are harmless and do not mark the number changed.
            total += count(bound, position + 1, nextChanged, nextTight, memo);
        }
        memo[position][changed][tight] = total;
        return total;
    }
}
