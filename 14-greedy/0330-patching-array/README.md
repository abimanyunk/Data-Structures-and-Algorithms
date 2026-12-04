# 330. Patching Array — Hard

[LeetCode problem](https://leetcode.com/problems/patching-array/)

## Beginner-friendly problem explanation

Add as few numbers as possible to a sorted array of positive integers. After patching, every target sum from 1 through `n` must be possible by choosing some positions. Each position may be used once per sum. Different sums can use different subsets.

```text
nums = [1,3], n = 6
use 1:        [0..1] covered; first gap = 2
patch 2:      [0..3] covered; first gap = 4
use 3:        [0..6] covered; done
```

## Prerequisite concepts

- A subset sum uses each selected position at most once.
- An interval `[0,covered]` means every integer there is reachable, not just the endpoints.
- Adding a usable number x creates a shifted copy of the interval from x through covered+x.

## Progressive hints

1. What is the smallest sum not covered initially?
2. How far can coverage extend by consuming a value at most one past the covered end?
3. If the next input is too large, how large can a patch be while still filling the gap?
4. Why is a larger legal extension at least as useful as a smaller one?

## Brute-force implementation with detailed comments

The [search strategy](brute-force/Solution.java) consumes any useful existing items, then tries every legal patch from 1 through the gap. It uses the current best result to cut off long branches. This is practical only for small targets and illustrates the set of choices the greedy solution avoids. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Start with first gap 1 for `[1,5,10]` and target 20. Use 1 to reach gap 2. Patch 2 to reach gap 4, then patch 4 to reach gap 8. Use 5 to reach gap 13. Use 10 to reach gap 23, so every target through 20 is covered with two patches.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Set the patch count and next input index. `miss=1` means the sum 0 is covered and 1 is the first gap. |
| 7–9 | If the next input is small enough to fill or overlap the gap, extend coverage and advance the input index. |
| 10–15 | Otherwise patch the gap itself. Doubling `miss` is equivalent to adding that patch value. |
| 17–19 | Return the number of added values once the first gap is greater than the target. |

## Optimized implementation

Track `covered`, the largest endpoint of uninterrupted coverage. Consume a free input whenever its value is at most `covered+1`. Otherwise add exactly `covered+1`. A long keeps the range endpoint safe when it grows past the signed int limit. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

Each original or optimized iteration consumes an input or adds one patch. Each patch at least doubles the first gap, so there are at most O(log(n+1)) patches. With m input items, time is O(m+log(n+1)) and auxiliary space is O(1). The baseline has a branching search and can visit exponentially many paths before pruning; its recursion depth is at most the initial binary-patch upper bound.

## Explanation of why the algorithm works

If 0 through c are covered and x≤c+1, the old interval and the shifted interval touch, covering through c+x. A free eligible input improves coverage without any patch. Otherwise a positive patch no larger than c+1 is required for the missing sum. Using the largest eligible patch extends coverage the farthest. Starting with a farther covered end can never prevent a future eligible extension, so choosing the gap is optimal.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,3]`, `6` | `1` | Patch the first gap |
| `[1,5,10]`, `20` | `2` | Several gaps before using all inputs |
| `[1,2,2]`, `5` | `0` | The input already covers every amount |
| `[2]`, `1` | `1` | No input can form 1 |
| `[1,2,31,33]`, `50` | `3` | Close successive gaps before consuming a large value |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java). The exhaustive variant runs the small fixtures. An additional signed-int boundary check runs on the original and optimized implementations.

## Common beginner mistakes

- Treating an ineligible large input as covered skips the gap.
- Using each number more than once within a subset gives false coverage.
- Using int for the next gap can overflow before the loop stops.

## Interview follow-up questions

- **What if input is unsorted?** Sort first so the next smallest unused number determines whether any free extension is possible.
- **Return the patches themselves?** Append each chosen gap to an output list when you increment the counter.

## Related practice problems

- [Maximum Number of Consecutive Values You Can Make](https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/) (Medium) uses the same coverage interval without patches.
- [Coin Change](https://leetcode.com/problems/coin-change/) (Medium) allows repeated use and needs a different strategy.

## Quick revision notes

- Keep uninterrupted coverage from zero.
- Use a free eligible input, otherwise patch the first gap.
