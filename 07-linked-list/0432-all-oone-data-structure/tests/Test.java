import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

class Test {
    private final AllOne actual = new AllOne();
    private final Map<String, Integer> expected = new HashMap<>();

    public static void main(String[] args) {
        run("+apple", "+banana", "+apple", "-apple", "-banana", "-apple");
        run("+alpha", "+beta", "+alpha", "+alpha", "-alpha", "+beta");
        run("+single", "-single", "+single");
        Random random = new Random(432);
        String[] keys = {"alpha", "beta", "gamma", "delta", "epsilon"};
        Test trial = new Test();
        for (int i = 0; i < 5000; i++) {
            String key = keys[random.nextInt(keys.length)];
            boolean add = !trial.expected.containsKey(key) || random.nextBoolean();
            trial.step(add, key);
        }
        System.out.println("3 fixed sequences and 5000 generated operations passed");
    }

    private static void run(String... operations) {
        Test test = new Test();
        test.checkExtremes();
        for (String operation : operations) {
            test.step(operation.charAt(0) == '+', operation.substring(1));
        }
    }

    private void step(boolean add, String key) {
        if (add) {
            actual.inc(key);
            expected.merge(key, 1, Integer::sum);
        } else {
            actual.dec(key);
            int remaining = expected.get(key) - 1;
            if (remaining == 0) expected.remove(key);
            else expected.put(key, remaining);
        }
        checkExtremes();
    }

    private void checkExtremes() {
        String min = actual.getMinKey();
        String max = actual.getMaxKey();
        if (expected.isEmpty()) {
            if (!min.isEmpty() || !max.isEmpty()) throw new AssertionError("Expected empty keys");
        } else if (expected.getOrDefault(min, 0).intValue() != Collections.min(expected.values())
                || expected.getOrDefault(max, 0).intValue() != Collections.max(expected.values())) {
            throw new AssertionError("Incorrect extrema for " + expected + ": " + min + ", " + max);
        }
    }
}
