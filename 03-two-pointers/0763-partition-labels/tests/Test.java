import java.util.*;

class Test {
    public static void main(String[] args) {
        check("ababcbacadefegdehijhklij", List.of(9,7,8));
        check("eccbbbbdec", List.of(10));
        check("abcd", List.of(1,1,1,1));
        check("aabb", List.of(2,2));
        check("abac", List.of(3,1));
        System.out.println("5 fixed cases passed");
    }

    private static void check(String s, List<Integer> expected) {
        Object actual = new Solution().partitionLabels(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
