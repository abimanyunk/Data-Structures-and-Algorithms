import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[][]{{1,4,3,1,3,2},{3,2,1,3,2,4},{2,3,3,2,3,1}}, 4);
        check(new int[][]{{3,3,3},{3,1,3},{3,3,3}}, 2);
        check(new int[][]{{3,0,3},{3,1,3},{3,3,3}}, 0);
        check(new int[][]{{5,5,5},{5,5,5}}, 0);
        check(new int[][]{{4,4,4,4},{4,1,1,4},{4,2,3,4},{4,4,4,4}}, 9);
        for (int code = 0; code < 19683; code++) {
            int[][] grid = new int[3][3];
            int digits = code;
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    grid[row][col] = digits % 3;
                    digits /= 3;
                }
            }
            // The center has a one-step route to each adjacent border cell.
            int lowestExit = Math.min(Math.min(grid[0][1], grid[2][1]),
                    Math.min(grid[1][0], grid[1][2]));
            check(grid, Math.max(0, lowestExit - grid[1][1]));
        }
        System.out.println("5 fixed and 19683 exhaustive small-grid cases passed");
    }

    private static void check(int[][] height, int expected) {
        Object actual = new Solution().trapRainWater(height);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
