class Test {
    public static void main(String[] args) {
        int[][] inputs = {{2,3,1,4}, {1,8,6,2,5,4,8,3,7}, {1,1}, {0,0,0}, {5,5,5,5}, {1,2,4,3}};
        int[] expected = {6, 49, 1, 0, 15, 4};
        for (int i = 0; i < inputs.length; i++) {
            check(inputs[i], expected[i]);
        }
        int count = inputs.length;
        for (int length = 2; length <= 6; length++) {
            // Decode each counter value in base 4 to enumerate heights 0–3.
            for (int key = 0; key < (1 << (2 * length)); key++) {
                int[] heights = new int[length];
                for (int i = 0; i < length; i++) {
                    heights[i] = (key >> (2 * i)) & 3;
                }
                int best = 0;
                for (int left = 0; left < length; left++) {
                    for (int right = left + 1; right < length; right++) {
                        best = Math.max(best, Math.min(heights[left], heights[right]) * (right - left));
                    }
                }
                check(heights, best);
                count++;
            }
        }
        System.out.println(count + " tests passed");
    }

    private static void check(int[] height, int expected) {
        int actual = new Solution().maxArea(height.clone());
        if (actual != expected) {
            throw new AssertionError(java.util.Arrays.toString(height) + ": " + actual + " != " + expected);
        }
    }
}
