class Solution {
    public int maximalRectangle(char[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        int[][] zeros = new int[rows + 1][cols + 1];
        for (int r = 1; r <= rows; r++) {
            for (int c = 1; c <= cols; c++) {
                zeros[r][c] = zeros[r - 1][c] + zeros[r][c - 1] - zeros[r - 1][c - 1]
                        + (matrix[r - 1][c - 1] == '0' ? 1 : 0);
            }
        }
        int best = 0;
        for (int top = 0; top < rows; top++) {
            for (int bottom = top + 1; bottom <= rows; bottom++) {
                for (int left = 0; left < cols; left++) {
                    for (int right = left + 1; right <= cols; right++) {
                        // Subtract the areas outside the chosen half-open rectangle.
                        int count = zeros[bottom][right] - zeros[top][right]
                                - zeros[bottom][left] + zeros[top][left];
                        if (count == 0) best = Math.max(best, (bottom - top) * (right - left));
                    }
                }
            }
        }
        return best;
    }
}
