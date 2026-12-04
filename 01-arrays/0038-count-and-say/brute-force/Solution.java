class Solution {
    public String countAndSay(int n) {
        String current = "1";
        for (int term = 1; term < n; term++) {
            String next = "";
            int start = 0;
            while (start < current.length()) {
                char digit = current.charAt(start);
                int end = start + 1;
                while (end < current.length() && current.charAt(end) == digit) {
                    end++;
                }
                // Concatenate count and digit in that order. This copies the old prefix.
                next = next + (end - start) + digit;
                start = end;
            }
            current = next;
        }
        return current;
    }
}
