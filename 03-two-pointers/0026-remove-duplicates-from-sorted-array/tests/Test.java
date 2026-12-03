import java.util.Arrays;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,1,2}, new int[]{1,2});
        check(new int[]{5}, new int[]{5});
        check(new int[]{0,0,0,0}, new int[]{0});
        check(new int[]{-100,-100,-1,0,100,100}, new int[]{-100,-1,0,100});
        check(new int[]{-2,-1,0,1,2}, new int[]{-2,-1,0,1,2});
        int count = 5;
        for (int length = 1; length <= 6; length++) {
            count += generate(new int[length], 0, -2);
        }
        System.out.println(count + " tests passed");
    }

    private static int generate(int[] values, int index, int minimum) {
        if (index == values.length) {
            check(values, Arrays.stream(values).distinct().toArray());
            return 1;
        }
        int count = 0;
        for (int value = minimum; value <= 2; value++) {
            values[index] = value;
            count += generate(values, index + 1, value);
        }
        return count;
    }

    private static void check(int[] values, int[] expected) {
        int[] actual = values.clone();
        int length = new Solution().removeDuplicates(actual);
        if (length != expected.length || !Arrays.equals(Arrays.copyOf(actual, length), expected)) {
            throw new AssertionError(Arrays.toString(values) + ": unexpected output prefix");
        }
    }
}
