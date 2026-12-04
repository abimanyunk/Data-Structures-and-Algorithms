# 632. Smallest Range Covering Elements from K Lists — Hard

[LeetCode problem](https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/)

## Beginner-friendly problem explanation

Find the narrowest inclusive range that contains at least one item from every sorted list. Return both endpoints. If two ranges have the same width, choose the one with the smaller left endpoint.

```text
A: [1, 5]
B: [2, 6]
C: [3, 7]
[1..3] covers 1,2,3   width 2
[5..7] covers 5,6,7   width 2   -> keep [1..3]
```

## Prerequisite concepts

- The width of `[a,b]` is `b-a`, regardless of how many integers lie inside.
- A tagged value stores both the number and its source list.
- A min-heap can retrieve the smallest of the current chosen values while a separate variable tracks the largest.

## Progressive hints

1. What range covers the first choices from all lists?
2. If the current minimum stays fixed, can advancing any larger chosen value improve the range?
3. What happens when the list that supplies the minimum has no more elements?

## Brute-force implementation with detailed comments

Flatten and sort the values with their list tags. For each left endpoint, scan right until every list is represented. This enumerates the shortest feasible window for every start, without reusing counts between starts. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[1,5],[2,6],[3,7]`, choose heads `1,2,3`, giving `[1,3]`. Advance the list with 1 to 5, then the list with 2 to 6, then the list with 3 to 7. The range `[5,7]` ties in width, so keep `[1,3]`. The next minimum 5 has no successor, ending the scan.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 2–13 | Compare a candidate with the current range, preferring smaller width, then smaller left endpoint. |
| 15–24 | Initialize the best endpoints and flatten every value together with its list ID. |
| 26–30 | Sort by value and prepare a frequency map for the current window. |
| 31–41 | Extend the right side, update its tag count, and evaluate a window whenever all list IDs are present. |
| 43–52 | Remove the left tag and advance the left boundary while coverage holds. Then advance right. |
| 54–56 | Return the best interval. |

## Optimized implementation

Use a heap containing one value from each list and track the maximum. Evaluate `[minimum, maximum]`, then advance the list that supplied the minimum. Stop when that list is exhausted. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

With N total values and k lists, the baseline takes O(N log N+N²) time and O(N+k) space. The original sorts the flattened values and scans them once, taking O(N log N) time and O(N+k) space. The heap processes at most N entries with O(log(k+1)) work each, giving O(N log(k+1)) time and O(k) working storage.

## Explanation of why the algorithm works

For a fixed lower bound, the smallest possible maximum comes from taking the first eligible value in each sorted list. The heap advances only a minimum head, which is the only move that can eventually raise the lower bound. Advancing a larger head sooner cannot improve a candidate with the same lower bound. When the minimum list is exhausted, moving the lower bound larger would remove that list from every future range.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]` | `[20,24]` | Coverage improves after several heap advances |
| `[[1,2,3],[1,2,3],[1,2,3]]` | `[1,1]` | Several zero-width ties, choose the smaller start |
| `[[1],[3]]` | `[1,3]` | Exactly one choice per list |
| `[[-5,-3],[-4,-2]]` | `[-5,-4]` | Negative values and a width tie |
| `[[1,5],[2,6],[3,7]]` | `[1,3]` | Choose the earlier equal-width range |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- A range with k values can still omit a list; check source IDs.
- Advancing the largest selected value usually expands the range instead of closing the left end.
- Ignoring the second tie rule can return the wrong endpoints.

## Interview follow-up questions

- **What if the lists are streams?** The heap method needs only one current value per stream.
- **What if the lists are unsorted?** Sort them first or use the original flattened sorting approach.

## Related practice problems

- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) (Hard) also advances one source at a time.
- [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (Hard) maintains complete coverage inside a sliding window.

## Quick revision notes

- Keep one chosen value from each source.
- Evaluate its min/max range and advance the source of the minimum.
