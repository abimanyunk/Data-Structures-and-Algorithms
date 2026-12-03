import java.util.Arrays;

class Test {
    public static void main(String[] args) {
        check(new int[]{}, 3, new int[]{});
        check(new int[]{3,2,2,3}, 3, new int[]{2,2});
        check(new int[]{2,2,2}, 2, new int[]{});
        check(new int[]{3,1,2}, 9, new int[]{1,2,3});
        check(new int[]{0,1,2,2,3,0,4,2}, 2, new int[]{0,0,1,3,4});
        int count = 5;
        int combinations = 1;
        for (int length = 0; length <= 6; length++, combinations *= 3) {
            for (int key = 0; key < combinations; key++) {
                int[] nums = new int[length];
                int digits = key;
                for (int i = 0; i < length; i++) {
                    nums[i] = digits % 3;
                    digits /= 3;
                }
                for (int val = 0; val <= 3; val++) {
                    int target = val;
                    int[] expected = Arrays.stream(nums).filter(x -> x != target).sorted().toArray();
                    check(nums, val, expected);
                    count++;
                }
            }
        }
        System.out.println(count + " tests passed");
    }

    private static void check(int[] values, int val, int[] expected) {
        int[] actual = values.clone();
        int length = new Solution().removeElement(actual, val);
        if (length != expected.length) {
            throw new AssertionError(Arrays.toString(values) + ": unexpected retained length");
        }
        Arrays.sort(actual, 0, length);
        if (!Arrays.equals(Arrays.copyOf(actual, length), expected)) {
            throw new AssertionError(Arrays.toString(values) + ": unexpected retained values");
        }
    }
}
