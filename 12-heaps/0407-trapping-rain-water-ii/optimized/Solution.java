import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};
    private record Cell(int row, int col, int level) {}
    public int trapRainWater(int[][] height) {
        int rows = height.length, cols = height[0].length;
        boolean[][] seen = new boolean[rows][cols];
        PriorityQueue<Cell> frontier = new PriorityQueue<>(Comparator.comparingInt(Cell::level));
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    frontier.add(new Cell(r, c, height[r][c]));
                    seen[r][c] = true;
                }
            }
        }
        int volume = 0;
        while (!frontier.isEmpty()) {
            Cell cell = frontier.remove();
            for (int d = 0; d < 4; d++) {
                int r = cell.row() + DR[d], c = cell.col() + DC[d];
                if (r < 0 || r >= rows || c < 0 || c >= cols || seen[r][c]) continue;
                seen[r][c] = true;
                int level = Math.max(cell.level(), height[r][c]);
                volume += level - height[r][c];
                // An enclosed neighbor passes its filled level on to the frontier.
                frontier.add(new Cell(r, c, level));
            }
        }
        return volume;
    }
}
