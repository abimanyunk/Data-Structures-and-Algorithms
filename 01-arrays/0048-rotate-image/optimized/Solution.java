class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            for (int col = row + 1; col < n; col++) {
                // Touch each pair across the diagonal exactly once.
                int saved = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = saved;
            }
        }
        for (int[] row : matrix) {
            for (int left = 0, right = n - 1; left < right; left++, right--) {
                int saved = row[left];
                row[left] = row[right];
                row[right] = saved;
            }
        }
    }
}
