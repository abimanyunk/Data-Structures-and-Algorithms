class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int end = s.length();
        while (end > 0) {
            while (end > 0 && s.charAt(end - 1) == ' ') end--;
            if (end == 0) break;
            int start = end;
            while (start > 0 && s.charAt(start - 1) != ' ') start--;
            // The slice is found backward but appended in its original order.
            if (result.length() > 0) result.append(' ');
            result.append(s, start, end);
            end = start;
        }
        return result.toString();
    }
}
