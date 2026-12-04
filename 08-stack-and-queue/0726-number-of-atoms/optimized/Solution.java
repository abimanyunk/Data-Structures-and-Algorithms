import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class Solution {
    public String countOfAtoms(String formula) {
        Map<String, Long> counts = new HashMap<>();
        Deque<Long> outer = new ArrayDeque<>();
        long scale = 1;
        int i = formula.length() - 1;
        while (i >= 0) {
            int end = i + 1;
            while (i >= 0 && Character.isDigit(formula.charAt(i))) i--;
            long count = end == i + 1 ? 1 : Long.parseLong(formula.substring(i + 1, end));
            char token = formula.charAt(i);
            if (token == ')') {
                // Entering a group from the right reveals its multiplier first.
                outer.push(scale);
                scale *= count;
                i--;
            } else if (token == '(') {
                scale = outer.pop();
                i--;
            } else {
                int symbolEnd = i + 1;
                while (Character.isLowerCase(formula.charAt(i))) i--;
                String symbol = formula.substring(i, symbolEnd);
                counts.merge(symbol, count * scale, Long::sum);
                i--;
            }
        }
        StringBuilder result = new StringBuilder();
        new TreeMap<>(counts).forEach((symbol, count) -> {
            result.append(symbol);
            if (count > 1) result.append(count);
        });
        return result.toString();
    }
}
