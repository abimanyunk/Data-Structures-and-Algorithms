import java.util.*;

class Test {
    public static void main(String[] args) {
        check(List.of("23:59","00:00"), 1);
        check(List.of("00:00","23:59","00:00"), 0);
        check(List.of("12:00","13:45","12:30"), 30);
        check(List.of("06:00","18:00"), 720);
        check(List.of("01:05","01:07","20:00"), 2);
        System.out.println("5 fixed cases passed");
    }

    private static void check(List<String> timePoints, int expected) {
        Object actual = new Solution().findMinDifference(timePoints);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
