class Solution {
    public int strangePrinter(String s) {
        return turns(s, 0, s.length() - 1);
    }
    private int turns(String s, int left, int right) {
        if (left > right) return 0;
        int best = 1 + turns(s, left + 1, right);
        for (int match = left + 1; match <= right; match++) {
            if (s.charAt(left) == s.charAt(match)) {
                // The turn for match can also supply the left endpoint.
                best = Math.min(best, turns(s, left + 1, match - 1) + turns(s, match, right));
            }
        }
        return best;
    }
}
