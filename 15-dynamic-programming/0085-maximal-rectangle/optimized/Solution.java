class Solution {
    public int maximalRectangle(char[][] matrix) {
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int[] stack = new int[cols];
        int best = 0;
        for (char[] row : matrix) {
            for (int col = 0; col < cols; col++) {
                heights[col] = row[col] == '1' ? heights[col] + 1 : 0;
            }
            int size = 0;
            for (int right = 0; right <= cols; right++) {
                int next = right == cols ? 0 : heights[right];
                while (size > 0 && heights[stack[size - 1]] >= next) {
                    int height = heights[stack[--size]];
                    int blocker = size == 0 ? -1 : stack[size - 1];
                    best = Math.max(best, height * (right - blocker - 1));
                }
                // A virtual zero at the end flushes bars without being stored.
                if (right < cols) stack[size++] = right;
            }
        }
        return best;
    }
}
