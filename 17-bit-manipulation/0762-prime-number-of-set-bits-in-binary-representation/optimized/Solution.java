class Solution {
    private static final int PRIME_COUNTS = (1 << 2) | (1 << 3) | (1 << 5) | (1 << 7)
            | (1 << 11) | (1 << 13) | (1 << 17) | (1 << 19) | (1 << 23) | (1 << 29) | (1 << 31);
    public int countPrimeSetBits(int left, int right) {
        int answer = 0;
        for (int value = left; value <= right; value++) {
            // Bring the set-bit count's prime flag into bit zero.
            answer += (PRIME_COUNTS >>> Integer.bitCount(value)) & 1;
        }
        return answer;
    }
}
