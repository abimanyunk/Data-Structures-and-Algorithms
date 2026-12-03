class Solution {
    public boolean isPalindrome(int x) {
        // A positive number ending in zero would need a leading zero to match.
        if (x < 0 || (x != 0 && x % 10 == 0)) {
            return false;
        }
        int remaining = x;
        int reversedSuffix = 0;
        while (remaining > reversedSuffix) {
            // Move the last remaining digit to the end of the reversed suffix.
            reversedSuffix = reversedSuffix * 10 + remaining % 10;
            remaining /= 10;
        }
        // Removing the last suffix digit skips the center of an odd-length input.
        return remaining == reversedSuffix || remaining == reversedSuffix / 10;
    }
}
