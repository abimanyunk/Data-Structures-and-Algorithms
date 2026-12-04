class Solution {
    public String fractionAddition(String expression) {
        long top = 0, bottom = 1;
        int i = 0;
        while (i < expression.length()) {
            int sign = 1;
            if (expression.charAt(i) == '+' || expression.charAt(i) == '-') {
                if (expression.charAt(i++) == '-') sign = -1;
            }
            long nextTop = 0, nextBottom = 0;
            while (expression.charAt(i) != '/') {
                nextTop = nextTop * 10 + expression.charAt(i++) - '0';
            }
            i++; // Skip the slash.
            while (i < expression.length() && Character.isDigit(expression.charAt(i))) {
                nextBottom = nextBottom * 10 + expression.charAt(i++) - '0';
            }
            top = top * nextBottom + sign * nextTop * bottom;
            bottom *= nextBottom;
            // Keep the accumulator reduced before reading another fraction.
            long factor = gcd(Math.abs(top), bottom);
            top /= factor;
            bottom /= factor;
        }
        return top + "/" + bottom;
    }
    private long gcd(long a, long b) {
        while (b != 0) {
            long rest = a % b;
            a = b;
            b = rest;
        }
        return a;
    }
}
