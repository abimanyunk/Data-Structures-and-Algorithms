class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int[][] rotated = new int[n][n];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                // Use untouched source values to fill clockwise destinations.
                rotated[col][n - 1 - row] = matrix[row][col];
            }
        }
        for (int row = 0; row < n; row++) {
            System.arraycopy(rotated[row], 0, matrix[row], 0, n);
        }
    }
}
