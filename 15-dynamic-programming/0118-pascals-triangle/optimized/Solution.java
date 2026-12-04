import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int row = 0; row < numRows; row++) {
            List<Integer> values = new ArrayList<>(row + 1);
            for (int col = 0; col <= row; col++) {
                if (col == 0 || col == row) {
                    values.add(1);
                } else {
                    // Both parents have already been computed in the previous row.
                    List<Integer> previous = triangle.get(row - 1);
                    values.add(previous.get(col - 1) + previous.get(col));
                }
            }
            triangle.add(values);
        }
        return triangle;
    }
}
