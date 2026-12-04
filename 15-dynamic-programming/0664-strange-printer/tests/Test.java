import java.util.*;

class Test {
    public static void main(String[] args) {
        check("aaabbb", 2);
        check("aba", 2);
        check("abcba", 3);
        check("ababa", 3);
        check("z", 1);
        for (int size = 1; size <= 6; size++) {
            Map<String, Integer> steps = allPaintings(size);
            for (int mask = 0; mask < (1 << size); mask++) {
                StringBuilder target = new StringBuilder();
                for (int i = 0; i < size; i++) target.append((mask & (1 << i)) == 0 ? 'a' : 'b');
                check(target.toString(), steps.get(target.toString()));
            }
        }
        System.out.println("5 fixed and 126 exhaustive binary-alphabet targets passed");
    }

    private static Map<String, Integer> allPaintings(int size) {
        String blank = "_".repeat(size);
        Map<String, Integer> steps = new HashMap<>();
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.add(blank);
        steps.put(blank, 0);
        while (!queue.isEmpty()) {
            String current = queue.remove();
            int distance = steps.get(current) + 1;
            for (int left = 0; left < size; left++) {
                for (int end = left + 1; end <= size; end++) {
                    for (char ink : new char[]{'a', 'b'}) {
                        String next = current.substring(0, left) + String.valueOf(ink).repeat(end - left)
                                + current.substring(end);
                        if (steps.putIfAbsent(next, distance) == null) queue.add(next);
                    }
                }
            }
        }
        return steps;
    }

    private static void check(String s, int expected) {
        Object actual = new Solution().strangePrinter(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
