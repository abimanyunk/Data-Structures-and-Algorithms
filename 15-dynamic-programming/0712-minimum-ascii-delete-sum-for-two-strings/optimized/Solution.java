class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        if (s1.length() < s2.length()) return minimumDeleteSum(s2, s1);
        int[] dp = new int[s2.length() + 1];
        for (int j = 1; j < dp.length; j++) dp[j] = dp[j - 1] + s2.charAt(j - 1);
        for (int i = 1; i <= s1.length(); i++) {
            char a = s1.charAt(i - 1);
            int diagonal = dp[0];
            dp[0] += a;
            for (int j = 1; j < dp.length; j++) {
                char b = s2.charAt(j - 1);
                int above = dp[j];
                dp[j] = a == b ? diagonal : Math.min(above + a, dp[j - 1] + b);
                // This old value becomes the next column's upper-left cell.
                diagonal = above;
            }
        }
        return dp[s2.length()];
    }
}
