class Solution {
    public String nearestPalindromic(String n) {
        long value = Long.parseLong(n);
        for (long distance = 1; ; distance++) {
            long lower = value - distance;
            // Test lower first to honor ties.
            if (lower >= 0 && palindrome(lower)) return Long.toString(lower);
            long upper = value + distance;
            if (palindrome(upper)) return Long.toString(upper);
        }
    }
    private boolean palindrome(long number) {
        String text = Long.toString(number);
        for (int left = 0, right = text.length() - 1; left < right; left++, right--) {
            if (text.charAt(left) != text.charAt(right)) return false;
        }
        return true;
    }
}
