class Solution {
    public String shortestPalindrome(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + reversed;
        int[] border = new int[combined.length()];
        for (int i = 1; i < combined.length(); i++) {
            int length = border[i - 1];
            // Fall back to the next shorter prefix that could still match.
            while (length > 0 && combined.charAt(i) != combined.charAt(length)) {
                length = border[length - 1];
            }
            if (combined.charAt(i) == combined.charAt(length)) length++;
            border[i] = length;
        }
        int keep = border[combined.length() - 1];
        return reversed.substring(0, s.length() - keep) + s;
    }
}
