class Solution {
    public boolean rotateString(String s, String goal) {
        int n = s.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        int[] prefix = new int[n];
        for (int i = 1, matched = 0; i < n; i++) {
            while (matched > 0 && goal.charAt(i) != goal.charAt(matched)) matched = prefix[matched - 1];
            if (goal.charAt(i) == goal.charAt(matched)) matched++;
            prefix[i] = matched;
        }
        for (int i = 0, matched = 0; i < 2 * n - 1; i++) {
            char current = s.charAt(i % n);
            // Fall back to a valid suffix instead of retrying a whole shift.
            while (matched > 0 && current != goal.charAt(matched)) matched = prefix[matched - 1];
            if (current == goal.charAt(matched)) matched++;
            if (matched == n) return true;
        }
        return false;
    }
}
