import java.util.PriorityQueue;

class KthLargest {
    private final int k;
    private final PriorityQueue<Integer> best = new PriorityQueue<>();
    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int value : nums) offer(value);
    }
    public int add(int value) {
        offer(value);
        return best.element();
    }
    private void offer(int value) {
        if (best.size() < k) best.add(value);
        else if (value > best.element()) {
            // Replace only the weakest retained observation.
            best.remove();
            best.add(value);
        }
    }
}
