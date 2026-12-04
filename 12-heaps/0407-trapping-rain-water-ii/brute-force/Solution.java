import java.util.ArrayDeque;

class Solution {
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};
    public int trapRainWater(int[][] height) {
        int rows = height.length, cols = height[0].length;
        int highest = 0, volume = 0;
        for (int[] row : height) for (int value : row) highest = Math.max(highest, value);
        for (int level = 1; level <= highest; level++) {
            boolean[][] leaks = new boolean[rows][cols];
            ArrayDeque<int[]> queue = new ArrayDeque<>();
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                        visit(height, r, c, level, leaks, queue);
                    }
                }
            }
            // Below-level cells reachable from the border cannot hold this layer.
            while (!queue.isEmpty()) {
                int[] cell = queue.remove();
                for (int d = 0; d < 4; d++) {
                    visit(height, cell[0] + DR[d], cell[1] + DC[d], level, leaks, queue);
                }
            }
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (height[r][c] < level && !leaks[r][c]) volume++;
                }
            }
        }
        return volume;
    }
    private void visit(int[][] height, int r, int c, int level, boolean[][] leaks,
                       ArrayDeque<int[]> queue) {
        if (r < 0 || r >= height.length || c < 0 || c >= height[0].length
                || leaks[r][c] || height[r][c] >= level) return;
        leaks[r][c] = true;
        queue.add(new int[]{r, c});
    }
}
