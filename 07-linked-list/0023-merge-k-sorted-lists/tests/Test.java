import java.util.Arrays;
import java.util.Random;

class Test {
    public static void main(String[] args) {
        check(new int[][]{{1,4,5},{1,3,4},{2,6}}, new int[]{1,1,2,3,4,4,5,6});
        check(new int[][]{}, new int[]{});
        check(new int[][]{{},{},{}}, new int[]{});
        check(new int[][]{{},{-4,-4,0},{},{0},{5}}, new int[]{-4,-4,0,0,5});
        check(new int[][]{{-10000,10000}}, new int[]{-10000,10000});
        Random random = new Random(23);
        for (int trial = 0; trial < 1_000; trial++) {
            int[][] lists = new int[random.nextInt(13)][];
            for (int i = 0; i < lists.length; i++) {
                lists[i] = random.ints(random.nextInt(8), -8, 9).sorted().toArray();
            }
            check(lists, Arrays.stream(lists).flatMapToInt(Arrays::stream).sorted().toArray());
        }
        System.out.println("1005 tests passed");
    }

    private static void check(int[][] lists, int[] expected) {
        ListNode[] heads = new ListNode[lists.length];
        for (int i = 0; i < lists.length; i++) {
            for (int j = lists[i].length - 1; j >= 0; j--) {
                heads[i] = new ListNode(lists[i][j], heads[i]);
            }
        }
        ListNode result = new Solution().mergeKLists(heads);
        for (int value : expected) {
            if (result == null || result.val != value) {
                throw new AssertionError(Arrays.deepToString(lists) + ": missing or incorrect node");
            }
            result = result.next;
        }
        if (result != null) {
            throw new AssertionError("Result has an unexpected suffix or cycle");
        }
    }
}
