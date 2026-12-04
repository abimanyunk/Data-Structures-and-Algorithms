class Solution {
    public int maximumSwap(int num) {
        char[] digits = Integer.toString(num).toCharArray();
        int bestRight = digits.length - 1;
        int left = -1, right = -1;
        for (int i = digits.length - 2; i >= 0; i--) {
            if (digits[i] > digits[bestRight]) bestRight = i;
            else if (digits[i] < digits[bestRight]) {
                // An earlier improved position beats every later candidate.
                left = i;
                right = bestRight;
            }
        }
        if (left < 0) return num;
        char saved = digits[left];
        digits[left] = digits[right];
        digits[right] = saved;
        return Integer.parseInt(new String(digits));
    }
}
