class Solution {
    public int longestPalindrome(String s) {
        int[] frequency = new int[128];
        for (int i = 0; i < s.length(); i++) frequency[s.charAt(i)]++;
        int paired = 0;
        for (int count : frequency) paired += 2 * (count / 2);
        // Any leftover character can supply the one center slot.
        return paired + (paired == s.length() ? 0 : 1);
    }
}
