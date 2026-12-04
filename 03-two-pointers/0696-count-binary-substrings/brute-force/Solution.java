class Solution {
    public int countBinarySubstrings(String s) {
        int total = 0;
        for (int end = 1; end < s.length(); end++) {
            char leftBit = s.charAt(end - 1), rightBit = s.charAt(end);
            if (leftBit == rightBit) continue;
            int left = end - 1, right = end;
            // Expand both sides equally around this one boundary.
            while (left >= 0 && right < s.length()
                    && s.charAt(left) == leftBit && s.charAt(right) == rightBit) {
                total++;
                left--;
                right++;
            }
        }
        return total;
    }
}
