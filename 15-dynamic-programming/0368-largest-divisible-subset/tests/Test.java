import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3}, List.of(1,2));
        check(new int[]{1,2,4,8}, List.of(1,2,4,8));
        check(new int[]{17}, List.of(17));
        check(new int[]{3,5,7}, List.of(3));
        check(new int[]{8,4,2,1,9,72}, List.of(1,2,4,8,72));
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, List<Integer> expected) {
        Object actual = new Solution().largestDivisibleSubset(nums);
        List<Integer> chain = ((List<?>) actual).stream().map(Integer.class::cast).sorted().toList();
        Set<Integer> input = new HashSet<>();
        for (int value : nums) input.add(value);
        if (chain.size() != expected.size() || new HashSet<>(chain).size() != chain.size()
                || !input.containsAll(chain)) throw new AssertionError("Invalid subset size or members");
        for (int i = 1; i < chain.size(); i++) {
            if (chain.get(i) % chain.get(i - 1) != 0) throw new AssertionError("Invalid chain");
        }
        actual = expected;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
