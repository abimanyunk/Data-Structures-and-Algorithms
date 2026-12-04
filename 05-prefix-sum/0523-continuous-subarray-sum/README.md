# 523. Continuous Subarray Sum — Medium

[LeetCode problem](https://leetcode.com/problems/continuous-subarray-sum/)

## Beginner-friendly problem explanation

Find whether any contiguous stretch of at least two items has a sum divisible by the positive integer k. Contiguous means you cannot skip values. A sum of zero qualifies. For `[23,2,4,6,7]` with k=6, the stretch `[2,4]` qualifies.

```text
prefix before 2: 23 -> remainder 5
prefix after 4:  29 -> remainder 5
difference:       6 -> divisible by 6
```

## Prerequisite concepts

- A prefix sum totals the input from the start to a boundary.
- `sum % k` is the remainder after dividing by positive k.
- A hash map can remember the earliest index for every remainder.

## Progressive hints

1. Can you test every stretch by extending a running sum from each start?
2. What does subtracting two equal remainders tell you about the difference of the full sums?
3. Why should the map retain the first index instead of the most recent one?

## Brute-force implementation with detailed comments

For each start, extend a running sum one entry at a time. Check divisibility when the stretch reaches length two. This avoids recomputing each full sum but still inspects quadratically many stretches. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

Start with remainder 0 at index −1. After 23 the remainder is 5, so record index 0. After 2 the remainder is 1. After 4 it returns to 5 at index 2. The difference `2−0=2` gives the legal interval `[2,4]`.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–9 | Create a map from remainders to earliest indexes and record the empty prefix at index −1. |
| 10–11 | Update the running remainder using the next number. |
| 13–17 | If it has appeared, test whether the distance to its first index is at least two. |
| 18–22 | Otherwise store the remainder and current index. Leave earlier entries unchanged. |
| 24–26 | Return false if no qualifying pair of prefixes was found. |

## Optimized implementation

Store the earliest boundary, measured as the number of input entries used rather than the last visited index. The empty prefix then has boundary zero. Test the difference between the current boundary and the recorded one. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The direct approach considers at most n(n−1)/2 legal stretches, taking O(n²) time and O(1) space. The map scans once in expected O(n) time with up to min(n+1,k) distinct remainders, so auxiliary space is O(min(n+1,k)).

## Explanation of why the algorithm works

The sum between two boundaries is the difference of their prefixes. That difference is divisible by k exactly when the prefixes have equal remainders. For a given current boundary, the earliest equal remainder gives the longest such stretch. If even that is too short, no later one can help.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[23,2,4,6,7]`, `6` | `true` | An interior pair sums to k |
| `[23,2,6,4,7]`, `13` | `false` | No matching range |
| `[0,0]`, `6` | `true` | Zero is a multiple of every positive k |
| `[6]`, `6` | `false` | One item is too short |
| `[1,0]`, `2` | `false` | Equal remainders can be only one index apart |
| `[6,0]`, `6` | `true` | Keeping the earliest remainder permits a length-two answer |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Checking just for a repeated remainder ignores the length minimum.
- Overwriting the first index can hide a later length-two range.
- Omitting the empty prefix misses qualifying ranges that start at index zero.

## Interview follow-up questions

- **Return the interval?** Save the two matching boundaries; the last included index is one before the ending boundary.
- **What if negative inputs are allowed?** Normalize negative remainders with floor modulo.

## Related practice problems

- [Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) (Medium) counts matches using remainder frequencies.
- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) (Medium) matches prefix differences without modulo.

## Quick revision notes

- Equal remainders mean a divisible difference.
- Keep the first occurrence and require distance ≥2.
