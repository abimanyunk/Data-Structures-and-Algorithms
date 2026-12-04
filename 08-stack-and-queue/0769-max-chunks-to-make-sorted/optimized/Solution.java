class Solution {
    public int maxChunksToSorted(int[] arr) {
        int maximum = -1, chunks = 0;
        for (int end = 0; end < arr.length; end++) {
            maximum = Math.max(maximum, arr[end]);
            // Nothing from this prefix needs to cross the boundary.
            if (maximum == end) chunks++;
        }
        return chunks;
    }
}
