import java.util.concurrent.ThreadLocalRandom;

class Solution {
    public int minMoves2(int[] nums) {
        int median = select(nums, nums.length / 2);
        long moves = 0;
        for (int value : nums) moves += Math.abs((long) value - median);
        return (int) moves;
    }
    private int select(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int pivot = nums[ThreadLocalRandom.current().nextInt(low, high + 1)];
            int firstEqual = low, scan = low, lastEqual = high;
            while (scan <= lastEqual) {
                if (nums[scan] < pivot) swap(nums, firstEqual++, scan++);
                else if (nums[scan] > pivot) swap(nums, scan, lastEqual--);
                else scan++;
            }
            // Discard the whole side that cannot contain the median index.
            if (target < firstEqual) high = firstEqual - 1;
            else if (target > lastEqual) low = lastEqual + 1;
            else return pivot;
        }
        return nums[low];
    }
    private void swap(int[] nums, int a, int b) {
        int saved = nums[a];
        nums[a] = nums[b];
        nums[b] = saved;
    }
}
