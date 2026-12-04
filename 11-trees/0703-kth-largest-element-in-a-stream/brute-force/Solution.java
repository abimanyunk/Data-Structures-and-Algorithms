import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class KthLargest {
    private final int k;
    private final List<Integer> values = new ArrayList<>();
    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int value : nums) values.add(value);
    }
    public int add(int value) {
        values.add(value);
        // The list retains the entire history and is re-sorted for each query.
        Collections.sort(values);
        return values.get(values.size() - k);
    }
}
