class Solution {
    public boolean judgeSquareSum(int c) {
        int limit = (int) Math.sqrt(c);
        for (int a = 0; a <= limit; a++) {
            int remaining = c - a * a;
            int b = (int) Math.sqrt(remaining);
            // Check exact equality instead of trusting a rounded square root.
            if (b * b == remaining) return true;
        }
        return false;
    }
}
