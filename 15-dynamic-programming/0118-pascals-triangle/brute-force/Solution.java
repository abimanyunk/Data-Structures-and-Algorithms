import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int row = 0; row < numRows; row++) {
            List<Integer> values = new ArrayList<>();
            for (int col = 0; col <= row; col++) values.add(choose(row, col));
            triangle.add(values);
        }
        return triangle;
    }
    private int choose(int total, int picked) {
        long value = 1;
        int count = Math.min(picked, total - picked);
        // Compute successive exact binomial coefficients without factorials.
        for (int i = 1; i <= count; i++) value = value * (total - i + 1) / i;
        return (int) value;
    }
}
