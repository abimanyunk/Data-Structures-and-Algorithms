import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public int nthUglyNumber(int n) {
        List<Integer> products = new ArrayList<>();
        long max = Integer.MAX_VALUE;
        for (long two = 1; two <= max; two *= 2) {
            for (long three = two; three <= max; three *= 3) {
                for (long five = three; five <= max; five *= 5) {
                    // Each exponent triple produces a different number.
                    products.add((int) five);
                }
            }
        }
        Collections.sort(products);
        return products.get(n - 1);
    }
}
