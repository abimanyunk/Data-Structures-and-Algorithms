import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        List<int[]> values = new ArrayList<>();
        for (int list = 0; list < nums.size(); list++) {
            for (int value : nums.get(list)) values.add(new int[]{value, list});
        }
        values.sort(Comparator.comparingInt(entry -> entry[0]));
        int bestLeft = values.get(0)[0], bestRight = values.get(values.size() - 1)[0];
        for (int left = 0; left < values.size(); left++) {
            Set<Integer> covered = new HashSet<>();
            for (int right = left; right < values.size(); right++) {
                covered.add(values.get(right)[1]);
                if (covered.size() == nums.size()) {
                    int a = values.get(left)[0], b = values.get(right)[0];
                    if (b - a < bestRight - bestLeft || (b - a == bestRight - bestLeft && a < bestLeft)) {
                        bestLeft = a;
                        bestRight = b;
                    }
                    // Any larger right endpoint only increases this start's width.
                    break;
                }
            }
        }
        return new int[]{bestLeft, bestRight};
    }
}
