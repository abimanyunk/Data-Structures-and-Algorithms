import java.util.*;

class Test {
    public static void main(String[] args) {
        check("sea", "eat", 231);
        check("delete", "leet", 403);
        check("abc", "abc", 0);
        check("a", "b", 195);
        check("az", "za", 194);
        System.out.println("5 fixed cases passed");
    }

    private static void check(String s1, String s2, int expected) {
        Object actual = new Solution().minimumDeleteSum(s1, s2);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
