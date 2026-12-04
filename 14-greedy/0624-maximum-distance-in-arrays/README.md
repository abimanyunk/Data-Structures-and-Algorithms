# 624. Maximum Distance in Arrays — Medium

[LeetCode problem](https://leetcode.com/problems/maximum-distance-in-arrays/)

## Beginner-friendly problem explanation

Each input list is sorted. Pick one number from one list and another number from a different list. Maximize the absolute difference. Even if one list contains the overall smallest and largest numbers, you cannot use both of them together.

```text
A: [-10000, 10000]   cannot pick both from A
B: [0]              best legal distance = 10000
```

## Prerequisite concepts

- A sorted list's first and last elements are its extremes.
- When comparing two lists, the farthest pair uses a maximum from one and a minimum from the other.
- Running extremes can summarize values from lists already processed.

## Progressive hints

1. For a pair of lists, which endpoint combinations can produce their greatest distance?
2. Could you test every pair of lists?
3. How can the current list compare against all earlier lists at once?
4. When should the current endpoints update the running extremes?

## Brute-force implementation with detailed comments

Compare every pair of distinct lists. Only their endpoint differences matter, so the direct version checks two differences per pair. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[[-10000,10000],[0]]`, initialize prior low and high to −10000 and 10000. The current list's first and last values both equal zero. Both cross-list differences are 10000. Only after comparing may the current values update the running extrema.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–5 | Read the first list's minimum and maximum and initialize the best distance. |
| 7–9 | For each later list, compare its last value with the earlier minimum and its first value with the earlier maximum. |
| 10–12 | Add this list's endpoints to the running extrema only after comparing. |
| 14–16 | Return the largest cross-list distance. |

## Optimized implementation

Keep only the minimum and maximum of previously processed lists. Compute both possible directions of the difference before updating those stored values. The original uses the same single-pass idea. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

For m lists with constant-time endpoint reads, the direct method checks m(m−1)/2 pairs, taking O(m²) time. The optimized and original versions do O(m) endpoint work. Each method uses O(1) auxiliary values.

## Explanation of why the algorithm works

For a pair consisting of one current and one earlier item, maximize either current−earlier or earlier−current. The first is maximized with the current list's last value and the smallest earlier value. The second uses the earlier maximum and the current first value. Every legal pair becomes eligible when its later list is processed.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[[1,2,3],[4,5],[1,2,3]]` | `4` | Best uses two different arrays |
| `[[1],[1]]` | `0` | Equal values in distinct arrays |
| `[[-10000,10000],[0]]` | `10000` | Cannot use both endpoints from the first array |
| `[[1],[2],[-8,9]]` | `10` | New minimum can pair with an earlier maximum |
| `[[-10,-7],[-2,-1]]` | `9` | All values negative |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Using the global minimum and maximum without tracking source lists can pick two values in the same list.
- Updating the extrema before evaluating this list creates the same error.
- Assuming every endpoint is nonnegative is unnecessary.

## Interview follow-up questions

- **Return the source lists?** Track which array supplied each running endpoint and store the winning pair.
- **If the lists are unsorted?** First scan each list for its true minimum and maximum.

## Related practice problems

- [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) (Easy) also compares a current value with an earlier extreme.
- [Maximum Difference Between Increasing Elements](https://leetcode.com/problems/maximum-difference-between-increasing-elements/) (Easy) adds a required direction to the difference.

## Quick revision notes

- Compare against prior extrema before updating them.
- Read only the endpoints of each sorted list.
