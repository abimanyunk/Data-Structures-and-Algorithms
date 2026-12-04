import java.util.*;

class Test {
    public static void main(String[] args) {
        check("2-1-1", List.of(0,2));
        check("2*3-4*5", List.of(-34,-14,-10,-10,10));
        check("11", List.of(11));
        check("10+5*2", List.of(20,30));
        check("1+2+3", List.of(6,6));
        System.out.println("5 fixed cases passed");
    }

    private static void check(String expression, List<Integer> expected) {
        Object actual = new Solution().diffWaysToCompute(expression);
        actual = ((List<?>) actual).stream().map(Integer.class::cast).sorted().toList();
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
