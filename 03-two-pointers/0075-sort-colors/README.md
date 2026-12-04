# 75. Sort Colors — Medium

[LeetCode problem](https://leetcode.com/problems/sort-colors/)

## Beginner-friendly problem explanation

Each array item is 0, 1, or 2. Rearrange the same array so all 0s come first, then all 1s, then all 2s. You are moving values, not changing how many of each color exist.

```text
array:  [ 0s | 1s | ? ? ? | 2s ]
              ^     ^   ^
             low   mid high
mid inspects the first unknown; high marks the last unknown.
```

## Prerequisite concepts

- A swap exchanges two array values without changing the counts.
- An inclusive interval `[mid, high]` is empty when `mid > high`.
- An invariant describes what is already true about the array after each step.

## Progressive hints

1. How can you rebuild the array if you first count each color?
2. Can you keep a finished zone for each color during a single pass?
3. Which swap introduces a new unknown value at the scan position?

## Brute-force implementation with detailed comments

Count all three colors, then rewrite the array with that many zeros, ones, and twos. This simple two-pass baseline is already linear and uses three counters. See the [commented Java baseline](brute-force/Solution.java).

## Step-by-step dry run

For `[2,0,1]`, swap the first 2 with the last 1 and shrink `high`, leaving `[1,0,2]`. Check the new 1 at `mid`, then advance. Swap the 0 with the beginning of the 1 zone to obtain `[0,1,2]`. The unknown zone is empty.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 3–18 | The merge helper copies both sorted slices into separate arrays and starts indexes at their beginnings. |
| 20–33 | Compare the current values. Write the smaller one and advance its slice index, then move the destination index. |
| 34–46 | Copy the remaining items from either slice. |
| 47–56 | Split every range with two or more values, recursively sort each half, and merge them. |
| 57–60 | Sort the full input range in place from the caller's point of view. |

## Optimized implementation

Keep four regions: finished zeros, finished ones, unknown values, and finished twos. Move zeros toward `low`, leave ones in the middle, and move twos past `high`. See the [optimized Java implementation](optimized/Solution.java).

## Time and space complexity derivation

The original merge sort does O(n) merging per level over O(log n) levels, so it takes O(n log n) time and O(n) peak auxiliary storage. Counting scans and writes n items. The optimized loop shrinks the unknown region by one every step. Both take O(n) time and O(1) auxiliary space.

## Explanation of why the algorithm works

A 0 swapped to `low` grows the finished zero zone. If a 1 was displaced, it lands in the just-finished part of the one zone. A 1 can extend that zone directly. A 2 swapped to `high` grows the finished two zone, but the incoming value is unclassified. Once there are no unknowns, the zones form the requested order.

## Edge cases and test cases

| Input | Expected | What it checks |
|---|---|---|
| `[2,0,2,1,1,0]` | `[0,0,1,1,2,2]` | Mixed values and duplicate twos |
| `[2,0,1]` | `[0,1,2]` | A swap from the right must be checked |
| `[1]` | `[1]` | Single element |
| `[2,2,2]` | `[2,2,2]` | Scan can stay still while the right boundary moves |
| `[0,0,1,2]` | `[0,0,1,2]` | Already sorted |

See the [test cases](tests/cases.json) and [Java harness](tests/Test.java).

## Common beginner mistakes

- Advancing `mid` after a swap with `high` can skip a zero.
- Starting `high` at the array length is out of bounds.
- A loop that stops at `mid == high` may leave the final value unchecked.

## Interview follow-up questions

- **More than three labels?** Counting can still work with one counter per possible label.
- **Stable for records with colors?** The in-place swaps are not stable; use a stable partition or a buffer if order within a color matters.

## Related practice problems

- [Move Zeroes](https://leetcode.com/problems/move-zeroes/) (Easy) uses an in-place boundary.
- [Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) (Easy) has two groups instead of three.

## Quick revision notes

- 0 goes left, 1 stays, 2 goes right.
- Recheck the incoming value after a right-side swap.
