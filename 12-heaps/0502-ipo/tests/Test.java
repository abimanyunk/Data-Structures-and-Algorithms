import java.util.*;

class Test {
    public static void main(String[] args) {
        check(2, 0, new int[]{1,2,3}, new int[]{0,1,1}, 4);
        check(3, 0, new int[]{1,2,3}, new int[]{0,1,2}, 6);
        check(2, 0, new int[]{4,5}, new int[]{1,2}, 0);
        check(1, 3, new int[]{1,9,5}, new int[]{2,3,0}, 12);
        check(5, 0, new int[]{0}, new int[]{0}, 0);
        Random random = new Random(502);
        for (int trial = 0; trial < 600; trial++) {
            int[] profits = random.ints(1 + random.nextInt(6), 0, 8).toArray();
            int[] requirements = random.ints(profits.length, 0, 15).toArray();
            int k = 1 + random.nextInt(profits.length);
            int capital = random.nextInt(5);
            check(k, capital, profits, requirements, exhaustive(k, capital, profits, requirements, 0));
        }
        System.out.println("5 fixed cases and 600 generated cases passed");
    }

    private static int exhaustive(int remaining, int capital, int[] profits, int[] requirements, int chosen) {
        int best = capital;
        if (remaining == 0) return best;
        for (int i = 0; i < profits.length; i++) {
            int bit = 1 << i;
            if ((chosen & bit) == 0 && requirements[i] <= capital) {
                best = Math.max(best, exhaustive(remaining - 1, capital + profits[i],
                        profits, requirements, chosen | bit));
            }
        }
        return best;
    }

    private static void check(int k, int capital, int[] profits, int[] requirements, int expected) {
        Object actual = new Solution().findMaximizedCapital(k, capital, profits, requirements);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
