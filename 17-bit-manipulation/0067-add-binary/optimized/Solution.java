class Solution {
    public String addBinary(String a, String b) {
        char[] result = new char[Math.max(a.length(), b.length()) + 1];
        int write = result.length;
        int carry = 0;
        int i = a.length() - 1, j = b.length() - 1;
        while (i >= 0 || j >= 0 || carry != 0) {
            int total = carry;
            if (i >= 0) total += a.charAt(i--) - '0';
            if (j >= 0) total += b.charAt(j--) - '0';
            // Reserve result positions right to left, the order in which digits arrive.
            result[--write] = (char) ('0' + total % 2);
            carry = total / 2;
        }
        return new String(result, write, result.length - write);
    }
}
