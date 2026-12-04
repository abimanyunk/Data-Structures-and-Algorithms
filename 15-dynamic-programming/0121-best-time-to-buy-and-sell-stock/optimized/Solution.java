class Solution {
    public int maxProfit(int[] prices) {
        int cheapest = prices[0], best = 0;
        for (int day = 1; day < prices.length; day++) {
            // Compare against a purchase made strictly before today.
            best = Math.max(best, prices[day] - cheapest);
            cheapest = Math.min(cheapest, prices[day]);
        }
        return best;
    }
}
