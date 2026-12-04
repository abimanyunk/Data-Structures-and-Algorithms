import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

class Solution {
    public String makeLargestSpecial(String s) {
        Set<String> seen = new HashSet<>();
        ArrayDeque<String> queue = new ArrayDeque<>();
        seen.add(s);
        queue.add(s);
        String best = s;
        while (!queue.isEmpty()) {
            String text = queue.remove();
            if (text.compareTo(best) > 0) best = text;
            for (int left = 0; left < text.length(); left++) {
                for (int middle = left + 1; middle < text.length(); middle++) {
                    if (!special(text, left, middle)) continue;
                    for (int right = middle + 1; right <= text.length(); right++) {
                        if (!special(text, middle, right)) continue;
                        // Swap two adjacent, independently special substrings.
                        String next = text.substring(0, left) + text.substring(middle, right)
                                + text.substring(left, middle) + text.substring(right);
                        if (seen.add(next)) queue.add(next);
                    }
                }
            }
        }
        return best;
    }
    private boolean special(String text, int start, int end) {
        int balance = 0;
        for (int i = start; i < end; i++) {
            balance += text.charAt(i) == '1' ? 1 : -1;
            if (balance < 0) return false;
        }
        return balance == 0;
    }
}
