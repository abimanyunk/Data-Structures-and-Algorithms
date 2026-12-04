import java.util.Arrays;

class Solution {
    public int longestPalindrome(String s) {
        char[] letters = s.toCharArray();
        Arrays.sort(letters);
        int paired = 0;
        for (int start = 0; start < letters.length;) {
            int end = start + 1;
            while (end < letters.length && letters[end] == letters[start]) end++;
            // Take the largest even number of copies in this run.
            paired += 2 * ((end - start) / 2);
            start = end;
        }
        return paired + (paired < letters.length ? 1 : 0);
    }
}
