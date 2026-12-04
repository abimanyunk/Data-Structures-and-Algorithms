import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    private record Entry(int value, int list, int index) {}
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<Entry> heads = new PriorityQueue<>(Comparator.comparingInt(Entry::value));
        int max = Integer.MIN_VALUE;
        for (int list = 0; list < nums.size(); list++) {
            int value = nums.get(list).get(0);
            heads.add(new Entry(value, list, 0));
            max = Math.max(max, value);
        }
        int left = heads.element().value(), right = max;
        while (true) {
            Entry min = heads.remove();
            if (max - min.value() < right - left
                    || (max - min.value() == right - left && min.value() < left)) {
                left = min.value();
                right = max;
            }
            List<Integer> source = nums.get(min.list());
            int next = min.index() + 1;
            // Without a new value from this source future ranges are infeasible.
            if (next == source.size()) break;
            int value = source.get(next);
            heads.add(new Entry(value, min.list(), next));
            max = Math.max(max, value);
        }
        return new int[]{left, right};
    }
}
