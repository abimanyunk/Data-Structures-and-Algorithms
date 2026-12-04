import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> result = new ArrayList<>(n);
        for (int root = 1; root <= Math.min(n, 9); root++) visit(root, n, result);
        return result;
    }
    private void visit(int prefix, int limit, List<Integer> result) {
        result.add(prefix);
        if (prefix > limit / 10) return;
        // Visit each prefix before appending its next digits.
        for (int digit = 0; digit < 10; digit++) {
            int child = prefix * 10 + digit;
            if (child > limit) break;
            visit(child, limit, result);
        }
    }
}
