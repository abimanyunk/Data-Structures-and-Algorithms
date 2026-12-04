import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char op = expression.charAt(i);
            if (op != '+' && op != '-' && op != '*') continue;
            // This split treats op as the final operation.
            List<Integer> left = diffWaysToCompute(expression.substring(0, i));
            List<Integer> right = diffWaysToCompute(expression.substring(i + 1));
            for (int a : left) {
                for (int b : right) {
                    results.add(op == '+' ? a + b : op == '-' ? a - b : a * b);
                }
            }
        }
        if (results.isEmpty()) results.add(Integer.parseInt(expression));
        return results;
    }
}
