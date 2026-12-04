import java.util.*;

class Test {
    public static void main(String[] args) {
        check(0, List.of("0:00"));
        check(1, List.of("0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"));
        check(8, List.of("11:31","11:47","11:55","11:59","7:31","7:47","7:55","7:59"));
        check(9, List.of());
        check(10, List.of());
        List<Set<String>> expectedByCount = new ArrayList<>();
        for (int count = 0; count <= 10; count++) expectedByCount.add(new TreeSet<>());
        for (int mask = 0; mask < 1024; mask++) {
            int hour = mask / 64;
            int minute = mask % 64;
            if (hour >= 12 || minute >= 60) continue;
            int count = 0;
            for (int bits = mask; bits > 0; bits /= 2) count += bits % 2;
            expectedByCount.get(count).add(String.format(java.util.Locale.ROOT, "%d:%02d", hour, minute));
        }
        for (int count = 0; count <= 10; count++) {
            check(count, new ArrayList<>(expectedByCount.get(count)));
        }
        System.out.println("5 fixed cases plus all 11 lit-count queries passed");
    }

    private static void check(int turnedOn, List<String> expected) {
        Object actual = new Solution().readBinaryWatch(turnedOn);
        actual = ((List<?>) actual).stream().map(String.class::cast).sorted().toList();
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
