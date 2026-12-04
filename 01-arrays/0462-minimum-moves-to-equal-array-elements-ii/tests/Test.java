import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3}, 2);
        check(new int[]{1,10,2,9}, 16);
        check(new int[]{-5,-1,2}, 7);
        check(new int[]{4,4,4}, 0);
        check(new int[]{9}, 0);
        check(new int[]{-1000000000,1000000000}, 2000000000);
        Random random = new Random(462);
        for (int trial = 0; trial < 500; trial++) {
            int[] nums = random.ints(1 + random.nextInt(15), -8, 9).toArray();
            int best = Integer.MAX_VALUE;
            for (int target = -8; target <= 8; target++) {
                int cost = 0;
                for (int value : nums) cost += Math.abs(value - target);
                best = Math.min(best, cost);
            }
            check(nums, best);
        }
        System.out.println("6 fixed cases and 500 generated cases passed");
    }

    private static void check(int[] nums, int expected) {
        Object actual = new Solution().minMoves2(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
