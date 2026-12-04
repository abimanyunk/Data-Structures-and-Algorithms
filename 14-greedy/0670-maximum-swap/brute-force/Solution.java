class Solution {
    public int maximumSwap(int num) {
        char[] digits = Integer.toString(num).toCharArray();
        int best = num;
        for (int i = 0; i < digits.length; i++) {
            for (int j = i + 1; j < digits.length; j++) {
                swap(digits, i, j);
                best = Math.max(best, Integer.parseInt(new String(digits)));
                // Restore the starting arrangement before the next candidate.
                swap(digits, i, j);
            }
        }
        return best;
    }
    private void swap(char[] digits, int a, int b) {
        char saved = digits[a];
        digits[a] = digits[b];
        digits[b] = saved;
    }
}
