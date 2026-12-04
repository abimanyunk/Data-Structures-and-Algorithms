class Solution {
    public int strangePrinter(String s) {
        StringBuilder runs = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) runs.append(s.charAt(i));
        }
        int n = runs.length();
        if (n == 0) return 0;
        int[][] dp = new int[n][n];
        for (int left = n - 1; left >= 0; left--) {
            dp[left][left] = 1;
            for (int right = left + 1; right < n; right++) {
                dp[left][right] = 1 + dp[left + 1][right];
                for (int match = left + 1; match <= right; match++) {
                    if (runs.charAt(left) != runs.charAt(match)) continue;
                    int middle = match == left + 1 ? 0 : dp[left + 1][match - 1];
                    // Share the turn already budgeted for the matching letter.
                    dp[left][right] = Math.min(dp[left][right], middle + dp[match][right]);
                }
            }
        }
        return dp[0][n - 1];
    }
}
