# 485. Max Consecutive Ones — Easy

[LeetCode problem](https://leetcode.com/problems/max-consecutive-ones/)

## Beginner-friendly problem explanation

Return the length of the longest uninterrupted group of ones in a binary array. A zero splits one run from the next. `[1,1,0,1,1,1]` has runs of lengths two and three, so the answer is 3.

```text
positions: [1 1] 0 [1 1 1]
lengths:     2       3
longest:             3
```

## Prerequisite concepts

- Consecutive means adjacent with no skipped positions.
- A running length describes the run that ends at the current index.
- A running maximum remembers the best result across all prefixes.

## Progressive hints

1. What would you count starting from a chosen index?
2. Can you reuse the preceding run length when the next value is another one?
3. When does a current run end?

## Brute-force implementation with detailed comments

Start at each index and measure how far a run of ones extends to its right. Record the maximum. This can recount much of the same run. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,1,0,1,1,1]`, the current lengths are `1,2,0,1,2,3`. The best values are `1,2,2,2,2,3`. The final run wins even though no zero follows it.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–4 | Start the longest-run and current-run counters at zero. |
| 5–8 | Scan each position and reset the current length when the digit is zero. |
| 9–11 | Otherwise extend the current run by one. |
| 12–16 | Update the record on every step and return it. |

## Optimized implementation

Scan once with two counters. Reset the current length to zero on a zero, extend on a one, and update the longest length. The original already has this optimal scan. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For n values, the direct baseline scans up to n values from each start and takes O(n²) time on an all-one input. The optimized and original scans take O(n) time. Each version uses O(1) auxiliary space.

## Explanation of why the algorithm works

While scanning left to right, the counter is zero on a zero and increases by exactly one on each adjacent one. It therefore equals the length of the run ending at the current position. Every run has a last position, so taking the maximum of these counters finds the longest.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[1,1,0,1,1,1]` | `3` | Best run reaches the final index |
| `[1,0,1,1,0,1]` | `2` | Separate runs |
| `[0,0]` | `0` | No ones |
| `[1]` | `1` | One value |
| `[1,1,1,1]` | `4` | Every value is in the same run |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Counting all ones ignores interruptions.
- Updating the best only on zeros misses a run at the end.
- Forgetting to reset merges distinct runs.

## Interview follow-up questions

- **Allow one zero to be flipped?** Use a sliding window that contains at most one zero.
- **Return the actual run?** Save its start and end when the best length grows.

## Related practice problems

- [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) (Medium) allows up to k zeros in a window.
- [Longest Continuous Increasing Subsequence](https://leetcode.com/problems/longest-continuous-increasing-subsequence/) (Easy) measures runs with a different condition.

## Quick revision notes

- Zero resets the run.
- Update the best while scanning.
