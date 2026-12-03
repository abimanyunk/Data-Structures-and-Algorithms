class Solution {
    public boolean isPalindrome(int x) {
        // A minus sign appears at only one end of a negative number.
        if (x < 0) {
            return false;
        }
        String digits = Integer.toString(x);
        // Build the entire reverse as text so a large reversed value still fits.
        String reversed = new StringBuilder(digits).reverse().toString();
        return digits.equals(reversed);
    }
}
