class Solution {
    public int minMoves(int[] nums) {
        long[] values = new long[nums.length];
        for (int i = 0; i < nums.length; i++) values[i] = nums[i];
        int moves = 0;
        while (true) {
            int largest = 0;
            long smallest = values[0];
            for (int i = 0; i < values.length; i++) {
                if (values[i] > values[largest]) largest = i;
                smallest = Math.min(smallest, values[i]);
            }
            if (values[largest] == smallest) return moves;
            // Apply the stated operation without touching the largest entry.
            for (int i = 0; i < values.length; i++) if (i != largest) values[i]++;
            moves++;
        }
    }
}
