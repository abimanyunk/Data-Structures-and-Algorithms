class Solution {
    public void setZeroes(int[][] matrix) {
        int[][] snapshot = new int[matrix.length][];
        for (int row = 0; row < matrix.length; row++) snapshot[row] = matrix[row].clone();
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (snapshot[row][col] != 0) continue;
                // Consult the snapshot; changes here must never create new triggers.
                for (int c = 0; c < matrix[row].length; c++) matrix[row][c] = 0;
                for (int r = 0; r < matrix.length; r++) matrix[r][col] = 0;
            }
        }
    }
}
