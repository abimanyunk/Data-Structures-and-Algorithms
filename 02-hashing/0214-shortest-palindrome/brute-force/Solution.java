class Solution {
    public String shortestPalindrome(String s) {
        for (int length = s.length(); length >= 0; length--) {
            boolean matches = true;
            for (int left = 0, right = length - 1; left < right; left++, right--) {
                if (s.charAt(left) != s.charAt(right)) {
                    matches = false;
                    break;
                }
            }
            // The first successful prefix is the longest one.
            if (matches) return new StringBuilder(s.substring(length)).reverse().append(s).toString();
        }
        throw new AssertionError("The empty prefix is always a palindrome");
    }
}
