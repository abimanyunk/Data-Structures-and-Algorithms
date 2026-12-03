import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Test {
    public static void main(String[] args) {
        check(new int[]{-1,0,1,2,-1,-4}, Set.of(List.of(-1,-1,2), List.of(-1,0,1)));
        check(new int[]{0,0,0,0}, Set.of(List.of(0,0,0)));
        check(new int[]{0,1,1}, Set.of());
        check(new int[]{-2,0,0,2,2}, Set.of(List.of(-2,0,2)));
        check(new int[]{-2,1,1}, Set.of(List.of(-2,1,1)));
        check(new int[]{-100000,0,100000}, Set.of(List.of(-100000,0,100000)));
        int count = 6;
        int combinations = 25;
        for (int length = 3; length <= 6; length++) {
            combinations *= 5;
            for (int key = 0; key < combinations; key++) {
                int[] nums = new int[length];
                int digits = key;
                for (int i = 0; i < length; i++) {
                    nums[i] = digits % 5 - 2;
                    digits /= 5;
                }
                check(nums, enumerate(nums));
                count++;
            }
        }
        System.out.println(count + " tests passed");
    }

    private static Set<List<Integer>> enumerate(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        Set<List<Integer>> expected = new HashSet<>();
        for (int i = 0; i < sorted.length; i++) {
            for (int j = i + 1; j < sorted.length; j++) {
                for (int k = j + 1; k < sorted.length; k++) {
                    if (sorted[i] + sorted[j] + sorted[k] == 0) {
                        expected.add(List.of(sorted[i], sorted[j], sorted[k]));
                    }
                }
            }
        }
        return expected;
    }

    private static void check(int[] input, Set<List<Integer>> expected) {
        List<List<Integer>> actual = new Solution().threeSum(input.clone());
        Set<List<Integer>> normalized = new HashSet<>();
        for (List<Integer> triplet : actual) {
            normalized.add(triplet.stream().sorted().toList());
        }
        if (normalized.size() != actual.size() || !normalized.equals(expected)) {
            throw new AssertionError(Arrays.toString(input) + ": " + actual + " != " + expected);
        }
    }
}
