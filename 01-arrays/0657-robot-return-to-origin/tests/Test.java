import java.util.*;

class Test {
    public static void main(String[] args) {
        check("UD", true);
        check("LL", false);
        check("RRDDLU", false);
        check("LRUD", true);
        check("UUUDDDLR", true);
        System.out.println("5 fixed cases passed");
    }

    private static void check(String moves, boolean expected) {
        Object actual = new Solution().judgeCircle(moves);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
