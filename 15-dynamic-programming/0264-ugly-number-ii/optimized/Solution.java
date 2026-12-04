class Solution {
    public int nthUglyNumber(int n) {
        int[] ugly = new int[n];
        ugly[0] = 1;
        int two = 0, three = 0, five = 0;
        for (int i = 1; i < n; i++) {
            long a = 2L * ugly[two], b = 3L * ugly[three], c = 5L * ugly[five];
            long next = Math.min(a, Math.min(b, c));
            ugly[i] = (int) next;
            // Consume every head that contributed this same result.
            if (a == next) two++;
            if (b == next) three++;
            if (c == next) five++;
        }
        return ugly[n - 1];
    }
}
