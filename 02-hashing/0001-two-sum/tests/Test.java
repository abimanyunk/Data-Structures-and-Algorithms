import java.util.Arrays;
class Test {
    public static void main(String[] args) {
        int[][] inputs = {{2,7,11,15},{3,2,4,8},{3,3},{-3,4,3,90},{0,4,3,0},{1,2}};
        int[] targets = {9,6,6,0,0,3};
        int[][] expected = {{0,1},{1,2},{0,1},{0,2},{0,3},{0,1}};
        for (int i=0;i<inputs.length;i++) {
            int[] actual = new Solution().twoSum(inputs[i],targets[i]);
            Arrays.sort(actual);
            if (!Arrays.equals(actual,expected[i])) throw new AssertionError("Case " + i);
        }
        System.out.println("6 tests passed");
    }
}
