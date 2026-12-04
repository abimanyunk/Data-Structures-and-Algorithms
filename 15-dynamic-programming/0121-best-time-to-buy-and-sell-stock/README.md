# 121. Best Time to Buy and Sell Stock — Easy

[LeetCode problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)

## Beginner-friendly problem explanation

Choose one day to buy a share and a later day to sell it. Return the greatest profit. Profit is the selling price minus the buying price. If every legal trade loses money or breaks even, return zero.

```text
day:      0  1  2  3  4  5
price:    7  1  5  3  6  4
             ^        ^
            buy      sell     profit = 6 - 1 = 5
```

## Prerequisite concepts

- Array position gives the order of days.
- A running minimum is the lowest value seen so far.
- The best profit should start at zero to allow making no trade.

## Progressive hints

1. How would you compare every valid buy/sell pair?
2. If today is your selling day, which past purchase gives the greatest profit?
3. Can you remember that price while scanning once?

## Brute-force implementation with detailed comments

Consider each buy day with every later sale day and record the maximum difference. Start the result at zero so negative profits are ignored. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

On `[7,1,5,3,6,4]`, the lowest earlier price falls from 7 to 1 on day 1. At price 5, record profit 4. At price 3, profit 2 is worse. At price 6, improve the result to 5. At price 4, keep 5.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Take the initial price as the best buy and start profit at 0. |
| 5–7 | Scan later days. A lower price becomes the buy for future sales. |
| 8–10 | Otherwise compute the profit at this selling price and save it if better. |
| 11–14 | Finish the scan and return the best recorded profit. |

## Optimized implementation

Track the minimum strictly earlier price and the best profit. For each day, evaluate selling before folding today's price into the running minimum. The original uses the same invariant with a conditional update. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Testing all pairs takes n(n−1)/2 price comparisons, O(n²) time. The single pass tests each possible selling day once, giving O(n) time. Both approaches store O(1) auxiliary values.

## Explanation of why the algorithm works

For a fixed sale day, every earlier buying day is legal. Subtracting the minimum earlier price gives the greatest possible difference. The scan evaluates that best difference for every sale day and keeps the maximum, or zero if none is positive.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[7,1,5,3,6,4]` | `5` | Best sale is after a later minimum |
| `[7,6,4,3,1]` | `0` | Decline gives no positive profit |
| `[2]` | `0` | There is no later day to sell |
| `[3,9,1,3]` | `6` | Maximum and minimum cannot be combined out of order |
| `[2,2,2]` | `0` | Ties do not create profit |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Subtracting the global minimum from the global maximum can sell before buying.
- Summing profits from several rising segments solves a multiple-trades problem.
- Returning a negative number ignores the option to skip the trade.

## Interview follow-up questions

- **Return the days as well?** Track the day of the running minimum and save both indexes whenever the best profit grows.
- **Allow multiple non-overlapping trades?** A different rule can accumulate each positive day-to-day increase.

## Related practice problems

- [Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) (Medium) permits multiple trades.
- [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) (Medium) relates a trade to a contiguous sum of price changes.

## Quick revision notes

- Keep the cheapest seen buy.
- Sell today for comparison, then update the minimum.
