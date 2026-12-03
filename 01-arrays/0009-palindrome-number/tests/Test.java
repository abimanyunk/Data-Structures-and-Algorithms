import java.util.Random;

class Test {
    public static void main(String[] args) {
        int[] examples = {0, -121, 121, 1001, 1231, 10, 2147447412, Integer.MAX_VALUE, Integer.MIN_VALUE};
        boolean[] expected = {true, false, true, true, false, false, true, false, false};
        Solution solution = new Solution();
        for (int i = 0; i < examples.length; i++) {
            check(solution, examples[i], expected[i]);
        }
        for (int x = -5_000; x <= 50_000; x++) {
            check(solution, x, mirrorMatches(x));
        }
        Random random = new Random(9);
        for (int i = 0; i < 10_000; i++) {
            int x = random.nextInt() & Integer.MAX_VALUE;
            check(solution, x, mirrorMatches(x));
        }
        System.out.println("65010 tests passed");
    }

    private static boolean mirrorMatches(int x) {
        String text = Integer.toString(x);
        for (int left = 0, right = text.length() - 1; left < right; left++, right--) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
        }
        return true;
    }

    private static void check(Solution solution, int x, boolean expected) {
        boolean actual = solution.isPalindrome(x);
        if (actual != expected) {
            throw new AssertionError("For " + x + ", expected " + expected + " but got " + actual);
        }
    }
}
