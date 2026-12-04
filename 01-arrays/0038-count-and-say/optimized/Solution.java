class Solution {
    public String countAndSay(int n) {
        String current = "1";
        for (int term = 1; term < n; term++) {
            current = describeRuns(current);
        }
        return current;
    }

    private String describeRuns(String digits) {
        StringBuilder next = new StringBuilder();
        int start = 0;
        while (start < digits.length()) {
            int end = start + 1;
            // Find the first position beyond this group of equal digits.
            while (end < digits.length() && digits.charAt(end) == digits.charAt(start)) {
                end++;
            }
            next.append(end - start).append(digits.charAt(start));
            start = end;
        }
        return next.toString();
    }
}
