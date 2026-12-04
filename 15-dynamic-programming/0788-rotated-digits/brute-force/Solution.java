class Solution {
    public int rotatedDigits(int n) {
        int count = 0;
        for (int value = 1; value <= n; value++) if (good(value)) count++;
        return count;
    }
    private boolean good(int value) {
        boolean changed = false;
        while (value > 0) {
            int digit = value % 10;
            if (digit == 3 || digit == 4 || digit == 7) return false;
            if (digit == 2 || digit == 5 || digit == 6 || digit == 9) changed = true;
            value /= 10;
        }
        return changed;
    }
}
