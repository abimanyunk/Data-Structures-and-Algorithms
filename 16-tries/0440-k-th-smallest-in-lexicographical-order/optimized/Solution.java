class Solution {
    public int findKthNumber(int n, int k) {
        long prefix = 1;
        int offset = k - 1;
        while (offset > 0) {
            int size = groupSize(n, prefix);
            if (offset >= size) {
                offset -= size;
                prefix++;
            } else {
                offset--;
                prefix *= 10;
            }
        }
        return (int) prefix;
    }
    private int groupSize(int limit, long prefix) {
        int size = 0;
        for (long low = prefix, high = prefix + 1; low <= limit; low *= 10, high *= 10) {
            // At this depth, count values in the clipped half-open range.
            size += (int) (Math.min(high, (long) limit + 1) - low);
        }
        return size;
    }
}
