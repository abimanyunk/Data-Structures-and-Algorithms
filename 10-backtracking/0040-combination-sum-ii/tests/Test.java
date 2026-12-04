import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

class Test {
    public static void main(String[] args) {
        check(new int[]{10,1,2,7,6,1,5}, 8, Set.of(List.of(1,1,6),List.of(1,2,5),List.of(1,7),List.of(2,6)));
        check(new int[]{2,5,2,1,2}, 5, Set.of(List.of(1,2,2),List.of(5)));
        check(new int[]{1,1,1,1}, 2, Set.of(List.of(1,1)));
        check(new int[]{3}, 3, Set.of(List.of(3)));
        check(new int[]{2}, 4, Set.of());
        check(new int[]{4,6}, 3, Set.of());
        Random random = new Random(40);
        for (int trial = 0; trial < 1_000; trial++) {
            int[] candidates = random.ints(1 + random.nextInt(10), 1, 9).toArray();
            int target = 1 + random.nextInt(30);
            check(candidates, target, enumerate(candidates, target));
        }
        System.out.println("1006 tests passed");
    }

    private static Set<List<Integer>> enumerate(int[] candidates, int target) {
        Set<List<Integer>> expected = new HashSet<>();
        for (int mask = 1; mask < (1 << candidates.length); mask++) {
            List<Integer> combo = new ArrayList<>();
            int sum = 0;
            for (int i = 0; i < candidates.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    combo.add(candidates[i]);
                    sum += candidates[i];
                }
            }
            if (sum == target) {
                expected.add(combo.stream().sorted().toList());
            }
        }
        return expected;
    }

    private static void check(int[] candidates, int target, Set<List<Integer>> expected) {
        List<List<Integer>> actual = new Solution().combinationSum2(candidates.clone(), target);
        Set<List<Integer>> normalized = new HashSet<>();
        for (List<Integer> combo : actual) {
            normalized.add(combo.stream().sorted().toList());
        }
        if (normalized.size() != actual.size() || !normalized.equals(expected)) {
            throw new AssertionError(Arrays.toString(candidates) + ", target " + target + ": " + actual);
        }
    }
}
