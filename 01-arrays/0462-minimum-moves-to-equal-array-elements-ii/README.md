# 462. Minimum Moves to Equal Array Elements II — Medium

[LeetCode problem](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/)

## Beginner-friendly problem explanation

One move increases or decreases a single number by 1. What is the smallest number of moves that makes every entry equal? If you choose target 2 for `[1,2,3]`, the first and last values each need one move. The best target is a median, a middle value after sorting.

```text
input:    1     2     3
           --> [2] <--
cost:     1     0     1   total 2
```

## Prerequisite concepts

- The cost to change a into b is the absolute difference `|a-b|`.
- A median has at least half of the values on each side, counting ties.
- A partition can group entries below, equal to, and above a pivot without sorting each group.

## Progressive hints

1. What does choosing a fixed target cost?
2. If the target moves one step right, which entries get farther away and which get closer?
3. Can you find a middle value without fully sorting the array?

## Brute-force implementation with detailed comments

Test every input value as the target and sum its distances. At least one median is an input value, so trying targets outside the array is unnecessary. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,10,2,9]`, sort mentally to `[1,2,9,10]`. The upper median is 9. The costs to reach 9 are `8,1,7,0`, totaling 16. Choosing the other middle value 2 also costs 16.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Declare the method, sort the input in place, and choose the middle index `length/2`. |
| 5–9 | For each item, calculate its difference from the median and add the absolute value to the move count. |
| 10–13 | Return the total and close the method and class. |

## Optimized implementation

Use randomized three-way selection to find the median without sorting the rest. Then do one distance pass. The accepted sorting version is a simpler deterministic option. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The direct baseline sums n distances for each of n targets, giving O(n²) time with O(1) additional storage. Sorting takes O(n log n) time on the implementation used here, plus a linear distance scan. Randomized selection takes expected O(n) time, worst-case O(n²), and O(1) auxiliary space when partitioning the input directly.

## Explanation of why the algorithm works

Pair the smallest sorted value with the largest, the next-smallest with the next-largest, and so on. A pair `a≤b` contributes at least `b-a`; every target between a and b achieves that bound. A median lies in every paired interval and, for odd length, is itself the unpaired middle. It reaches the sum of all lower bounds.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,2,3]` | `2` | Odd-length median |
| `[1,10,2,9]` | `16` | Even-length middle interval |
| `[-5,-1,2]` | `7` | Negative values |
| `[4,4,4]` | `0` | Already equal |
| `[9]` | `0` | One value |
| `[-1000000000,1000000000]` | `2000000000` | Wide signed range |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The harness tests 500 generated arrays against an exhaustive scan of every integer target in their value range.

## Common beginner mistakes

- Choosing the mean can increase absolute-distance cost.
- An odd-length median and an even-length middle interval are both valid ways to find a target.
- Subtracting in int before widening can overflow for wider value ranges.

## Interview follow-up questions

- **If all steps may only increase?** The best feasible target is the maximum.
- **If a position has a different cost per step?** Choose a weighted median so weight on either side is balanced.

## Related practice problems

- [Minimum Moves to Equal Array Elements](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/) (Medium) has a different move rule and targets the minimum in its relative view.
- [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) (Medium) practices partition-based selection.

## Quick revision notes

- Minimize the sum of absolute distances with a median.
- Select or sort, then sum the gaps.
