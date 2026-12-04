class Solution {
    public String nearestPalindromic(String n) {
        long value = Long.parseLong(n);
        long power = 1;
        for (int i = 0; i < n.length(); i++) power *= 10;
        int half = (n.length() + 1) / 2;
        long prefix = Long.parseLong(n.substring(0, half));
        long best = power / 10 - 1;
        if (best == value || better(power + 1, best, value)) best = power + 1;
        for (long left = prefix - 1; left <= prefix + 1; left++) {
            String text = Long.toString(left);
            if (text.length() != half) continue;
            StringBuilder mirror = new StringBuilder(text);
            // The odd-length middle digit must not be duplicated.
            for (int i = n.length() / 2 - 1; i >= 0; i--) mirror.append(text.charAt(i));
            long candidate = Long.parseLong(mirror.toString());
            if (candidate != value && better(candidate, best, value)) best = candidate;
        }
        return Long.toString(best);
    }
    private boolean better(long next, long best, long target) {
        long a = Math.abs(next - target), b = Math.abs(best - target);
        return a < b || (a == b && next < best);
    }
}
