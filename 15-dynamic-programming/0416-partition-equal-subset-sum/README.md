# 416. Partition Equal Subset Sum — Medium

[LeetCode problem](https://leetcode.com/problems/partition-equal-subset-sum/)

## Beginner-friendly problem explanation

Can the input positions be divided into two groups whose values add to the same sum? Each item belongs to exactly one group. If the full sum is even, it is enough to find one group whose sum is half of that total. Everything left goes into the second group.

```text
numbers: [1, 5, 11, 5]    total: 22
one group: [11]          sum 11
rest:      [1, 5, 5]     sum 11
```

## Prerequisite concepts

- A subset takes some array positions, each at most once.
- A Boolean DP entry can represent whether a particular sum is reachable.
- When updating one array in place, processing bigger sums first keeps smaller source sums from using the current value already.

## Progressive hints

1. Why can an odd total never split equally?
2. If the target is half the total, what question should `dp[s]` answer?
3. Why does looping upward let a value contribute more than once?

## Brute-force implementation with detailed comments

The recursive baseline considers using or skipping one value at a time. It stops when it reaches the target, runs out of values, or makes the remainder negative. This makes the subset choices explicit but can revisit the same remainder. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,5,11,5]`, the target is 11. Initially only 0 is reachable. After 1, reachable sums up to 11 are 0 and 1. After 5, they include 5 and 6. The value 11 can add to the reachable zero sum, making 11 reachable. The rest sum to 11 as well.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–8 | Import collections, read the array length, and calculate the total. |
| 10–11 | Reject an odd total. |
| 13–14 | Allocate reachable flags for the problem's fixed bound, with zero reachable initially. |
| 15–18 | For each number, scan the sums downward and mark a sum reachable if subtracting this number was already possible. |
| 19–24 | Return early if the half target becomes reachable; otherwise return its final flag. |

## Optimized implementation

Use the original one-dimensional reachability idea, but size the table to the actual half target. Update backward so each number is available only once per round. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n items, the baseline can examine O(2^n) choice paths with O(n) stack space. With half-target T, the optimized version tries at most T sums for each number, for O(nT) time and O(T) working space. The original scans a fixed capacity of 10,000 per number.

## Explanation of why the algorithm works

Before processing an item x, each true entry represents a subset of the earlier items. A subset of sum s after this step either excludes x, keeping the old flag, or includes x, requiring an earlier sum of s−x. Descending updates ensure s−x has not yet changed in this round. This establishes exactly the attainable subset sums at the end.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,5,11,5]` | `true` | A singleton can equal a combination |
| `[1,2,3,5]` | `false` | Odd total cannot split in half |
| `[2,2,3,5]` | `false` | Even total can still have no matching subset |
| `[1]` | `false` | One positive item |
| `[100,100]` | `true` | Each side can use one equal number |
| `[3,3,3,4,5]` | `true` | Several usable copies of the same value |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Checking only that the total is even is insufficient.
- Updating from low to high can reuse an input position.
- Treating numeric value as unique can discard valid duplicate items.

## Interview follow-up questions

- **Can you return both groups?** Store predecessor information as new sums become reachable, then recover the chosen indexes.
- **What if negatives are allowed?** Include a wider range of reachable sums and avoid early overshoot pruning.

## Related practice problems

- [Target Sum](https://leetcode.com/problems/target-sum/) (Medium) counts ways using subset-sum reasoning.
- [Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) (Medium) enumerates subsets without reusing positions.

## Quick revision notes

- Reject odd totals, then test half the total.
- Update from high to low for 0/1 choices.
