class Solution {
    public int minSteps(int n) {
        int[] best = new int[n + 1];
        for (int size = 2; size <= n; size++) {
            best[size] = size; // Copy one A, then paste size - 1 times.
            for (int previous = 2; previous < size; previous++) {
                if (size % previous == 0) {
                    best[size] = Math.min(best[size], best[previous] + size / previous);
                }
            }
        }
        return best[n];
    }
}
