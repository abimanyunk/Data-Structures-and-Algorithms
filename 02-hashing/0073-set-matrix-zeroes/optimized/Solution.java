class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean clearTop = false, clearLeft = false;
        for (int col = 0; col < cols; col++) clearTop |= matrix[0][col] == 0;
        for (int row = 0; row < rows; row++) clearLeft |= matrix[row][0] == 0;
        for (int row = 1; row < rows; row++) {
            for (int col = 1; col < cols; col++) {
                if (matrix[row][col] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][col] = 0;
                }
            }
        }
        // Preserve boundary markers until all interior cells have used them.
        for (int row = 1; row < rows; row++) {
            for (int col = 1; col < cols; col++) {
                if (matrix[row][0] == 0 || matrix[0][col] == 0) matrix[row][col] = 0;
            }
        }
        if (clearTop) for (int col = 0; col < cols; col++) matrix[0][col] = 0;
        if (clearLeft) for (int row = 0; row < rows; row++) matrix[row][0] = 0;
    }
}
