class Solution {
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) return false;
        if (s.isEmpty()) return true;
        for (int start = 0; start < s.length(); start++) {
            int offset = 0;
            // Wrap after the final source position.
            while (offset < s.length()
                    && s.charAt((start + offset) % s.length()) == goal.charAt(offset)) offset++;
            if (offset == s.length()) return true;
        }
        return false;
    }
}
