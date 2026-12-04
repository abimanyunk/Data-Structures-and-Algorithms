import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class Solution {
    private int index;
    public String countOfAtoms(String formula) {
        index = 0;
        Map<String, Long> counts = group(formula);
        StringBuilder result = new StringBuilder();
        new TreeMap<>(counts).forEach((name, amount) -> {
            result.append(name);
            if (amount > 1) result.append(amount);
        });
        return result.toString();
    }
    private Map<String, Long> group(String text) {
        Map<String, Long> counts = new HashMap<>();
        while (index < text.length() && text.charAt(index) != ')') {
            if (text.charAt(index) == '(') {
                index++;
                Map<String, Long> inside = group(text);
                index++; // Skip the matching close.
                long scale = number(text);
                inside.forEach((name, amount) -> counts.merge(name, amount * scale, Long::sum));
            } else {
                int start = index++;
                while (index < text.length() && Character.isLowerCase(text.charAt(index))) index++;
                String name = text.substring(start, index);
                counts.merge(name, number(text), Long::sum);
            }
        }
        return counts;
    }
    private long number(String text) {
        int start = index;
        while (index < text.length() && Character.isDigit(text.charAt(index))) index++;
        return start == index ? 1 : Long.parseLong(text.substring(start, index));
    }
}
