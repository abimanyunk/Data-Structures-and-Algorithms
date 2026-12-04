import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,1,2,6,7,5,1}, 2, new int[]{0,3,5});
        check(new int[]{1,2,1,2,1,2,1,2,1}, 2, new int[]{0,2,4});
        check(new int[]{8,9,10}, 1, new int[]{0,1,2});
        check(new int[]{4,4,7,7,9,9}, 2, new int[]{0,2,4});
        check(new int[]{4,1,8,2,9}, 1, new int[]{0,2,4});
        Random random = new Random(689);
        for (int trial = 0; trial < 600; trial++) {
            int[] nums = random.ints(3 + random.nextInt(12), 1, 7).toArray();
            int width = 1 + random.nextInt(nums.length / 3);
            check(nums, width, exact(nums, width));
        }
        System.out.println("5 fixed and 600 exhaustive-triple reference cases passed");
    }

    private static int[] exact(int[] nums, int width) {
        int best = Integer.MIN_VALUE;
        int[] chosen = new int[3];
        for (int a = 0; a + 3 * width <= nums.length; a++) {
            for (int b = a + width; b + 2 * width <= nums.length; b++) {
                for (int c = b + width; c + width <= nums.length; c++) {
                    int total = 0;
                    for (int i = 0; i < width; i++) total += nums[a + i] + nums[b + i] + nums[c + i];
                    if (total > best) {
                        best = total;
                        chosen = new int[]{a, b, c};
                    }
                }
            }
        }
        return chosen;
    }

    private static void check(int[] nums, int k, int[] expected) {
        Object actual = new Solution().maxSumOfThreeSubarrays(nums, k);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
