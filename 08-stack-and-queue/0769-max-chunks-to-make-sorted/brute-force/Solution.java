class Solution {
    public int maxChunksToSorted(int[] arr) {
        int chunks = 0;
        for (int start = 0; start < arr.length;) {
            int small = arr[start], large = arr[start];
            int end = start;
            while (true) {
                small = Math.min(small, arr[end]);
                large = Math.max(large, arr[end]);
                // All values are unique, so these extremes imply the exact chunk contents.
                if (small == start && large == end) break;
                end++;
            }
            chunks++;
            start = end + 1;
        }
        return chunks;
    }
}
