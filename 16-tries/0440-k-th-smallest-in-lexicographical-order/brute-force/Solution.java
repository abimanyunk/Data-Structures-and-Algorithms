class Solution {
    public int findKthNumber(int n, int k) {
        int current = 1;
        for (int rank = 1; rank < k; rank++) {
            if (current <= n / 10) {
                current *= 10;
            } else {
                // Climb until we can take a sibling within the bound.
                while (current >= n || current % 10 == 9) current /= 10;
                current++;
            }
        }
        return current;
    }
}
