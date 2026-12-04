import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new char[][]{"10100".toCharArray(),"10111".toCharArray(),"11111".toCharArray(),"10010".toCharArray()}, 6);
        check(new char[][]{"0".toCharArray()}, 0);
        check(new char[][]{"1".toCharArray()}, 1);
        check(new char[][]{"111".toCharArray(),"111".toCharArray()}, 6);
        check(new char[][]{"11011".toCharArray()}, 2);
        check(new char[][]{"1".toCharArray(),"1".toCharArray(),"0".toCharArray(),"1".toCharArray()}, 2);
        for (int rows = 1; rows <= 3; rows++) {
            for (int cols = 1; cols <= 4; cols++) {
                for (int mask = 0; mask < (1 << (rows * cols)); mask++) {
                    char[][] matrix = new char[rows][cols];
                    for (int row = 0; row < rows; row++) {
                        for (int col = 0; col < cols; col++) {
                            matrix[row][col] = ((mask >> (row * cols + col)) & 1) == 0 ? '0' : '1';
                        }
                    }
                    check(matrix, inspectRectangles(matrix));
                }
            }
        }
        System.out.println("6 fixed cases and every binary grid up to 3×4 passed");
    }

    private static int inspectRectangles(char[][] matrix) {
        int best = 0;
        for (int top = 0; top < matrix.length; top++) {
            for (int left = 0; left < matrix[0].length; left++) {
                for (int bottom = top; bottom < matrix.length; bottom++) {
                    for (int right = left; right < matrix[0].length; right++) {
                        boolean allOnes = true;
                        for (int row = top; row <= bottom; row++) {
                            for (int col = left; col <= right; col++) {
                                allOnes &= matrix[row][col] == '1';
                            }
                        }
                        if (allOnes) best = Math.max(best, (bottom - top + 1) * (right - left + 1));
                    }
                }
            }
        }
        return best;
    }

    private static void check(char[][] matrix, int expected) {
        Object actual = new Solution().maximalRectangle(matrix);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
