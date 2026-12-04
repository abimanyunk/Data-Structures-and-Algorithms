import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        return compute(expression, new HashMap<>());
    }
    private List<Integer> compute(String fragment, Map<String, List<Integer>> memo) {
        List<Integer> saved = memo.get(fragment);
        if (saved != null) return saved;
        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < fragment.length(); i++) {
            char op = fragment.charAt(i);
            if (op != '+' && op != '-' && op != '*') continue;
            List<Integer> left = compute(fragment.substring(0, i), memo);
            List<Integer> right = compute(fragment.substring(i + 1), memo);
            for (int a : left) {
                for (int b : right) {
                    results.add(op == '+' ? a + b : op == '-' ? a - b : a * b);
                }
            }
        }
        if (results.isEmpty()) results.add(Integer.parseInt(fragment));
        // Store the complete list, including repeated results.
        memo.put(fragment, results);
        return results;
    }
}
