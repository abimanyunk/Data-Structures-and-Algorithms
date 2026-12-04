class Solution {
    public int minSteps(int n) {
        int operations = 0;
        for (int factor = 2; factor <= n / factor; factor++) {
            while (n % factor == 0) {
                // This factor represents one copy and factor - 1 pastes.
                operations += factor;
                n /= factor;
            }
        }
        return operations + (n > 1 ? n : 0);
    }
}
