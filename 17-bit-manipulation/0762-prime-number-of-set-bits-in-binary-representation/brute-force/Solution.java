class Solution {
    public int countPrimeSetBits(int left, int right) {
        int answer = 0;
        for (int value = left; value <= right; value++) {
            int ones = 0;
            String binary = Integer.toBinaryString(value);
            for (int i = 0; i < binary.length(); i++) if (binary.charAt(i) == '1') ones++;
            if (prime(ones)) answer++;
        }
        return answer;
    }
    private boolean prime(int n) {
        if (n < 2) return false;
        for (int d = 2; d * d <= n; d++) if (n % d == 0) return false;
        return true;
    }
}
