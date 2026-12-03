# 27. Remove Element — Easy

[LeetCode problem](https://leetcode.com/problems/remove-element/) · Two pointers

## Beginner-friendly problem explanation

Remove every occurrence of a given value `val` from the part of the array the judge will read. Place all other values at the front and return their count. The surviving values can be in any order, but their counts still matter. The physical length of the Java array stays the same.

```text
input:    [3, 2, 2, 3]   val = 3
keep:         ^  ^
output:   [2, 2 | _, _]
                ^
                k = 2
```

If every item matches, return 0. If nothing matches, return the full length.

## Prerequisite concepts

- The active range is the part of the array still relevant to the algorithm. `[0, end)` includes index 0 and excludes `end`.
- To test membership in the output, values must be compared to `val`, not to their neighbors.
- When order can change, a gap can be filled using the last active value instead of shifting all later values.

## Progressive hints

1. What could you do to close a gap after deleting a value?
2. How many times would the last value move if the first several positions all equal `val`?
3. Do surviving values need to keep their original order?
4. If you fill a gap with the last active value, what happens when that last value also equals `val`?

## Brute-force implementation with detailed comments

The [shift-based baseline](brute-force/Solution.java) scans the active range. On a match, shift every later active element one slot left and reduce the active length by one. Recheck the same index because a new item now occupies that slot. It preserves order but may move the same survivor many times.

## Step-by-step dry run

For `[3,2,2,3]` and `val = 3`, the tail-replacement method starts with `index = 0` and `end = 4`.

| Index | End before | Value | Decision | Active range after |
|---:|---:|---:|---|---|
| 0 | 4 | 3 | Replace with old last value 3, recheck | `[3,2,2]` |
| 0 | 3 | 3 | Replace with old last value 2, recheck | `[2,2]` |
| 0 | 2 | 2 | Keep and advance | `[2,2]` |
| 1 | 2 | 2 | Keep and advance | `[2,2]` |

The index meets the active end at 2. Return 2.

## Original accepted code, unchanged

[Exact Java submission](original/Solution.java) · [Submission metadata](metadata.json)

## Line-by-line explanation of your code

| Original lines | What happens |
|---|---|
| 1–2 | Define the class and the method that changes the input array and returns a count. |
| 3 | Set `count` to 0. It tracks both how many values survived and where the next survivor goes. |
| 4 | Inspect each array position in its original order. |
| 5 | Check whether this value should survive. |
| 6 | Write the value at index `count`, then increment `count`. A write can land on the same position the read came from. |
| 7–8 | Finish processing the current value and continue the scan. |
| 9–11 | Return the length of the kept prefix and close the method and class. |

## Optimized implementation

The [tail-replacement Java version](optimized/Solution.java) shrinks the active range each time it removes a matching value. It copies just one tail value into the gap and checks that replacement. Like the original, it runs in linear time. It can use fewer writes when matches are rare. The original's forward compaction is preferable if surviving values must stay in their original order.

## Time and space complexity derivation

For `n` input items, repeated shifts can take `(n-1) + (n-2) + … + 1` moves when every item matches. This costs `O(n²)) time and constant auxiliary space. The original reads `n` items and writes once per survivor, giving `O(n)` time and `O(1)` extra space.

With tail replacement, every iteration either moves the scan index forward or moves the active end backward by one. The unprocessed range shrinks by one either way, so it takes `O(n)) time and `O(1)` extra space.

## Explanation of why the algorithm works

Before every tail-replacement iteration, all positions before the scan index are confirmed survivors. The active range from the scan index to the end holds the still-unchecked items. If the current value survives, advance the index and grow the confirmed prefix. If it matches, discard it by filling its slot from the last active position and shrinking the active range. This moves one unclassified value and discards only the matching one. When the index reaches the end, no unchecked values remain.

## Edge cases and test cases

| Input | val | Expected survivors | Why |
|---|---:|---|---|
| `[]` | 3 | `[]` | No positions to read |
| `[2,2,2]` | 2 | `[]` | Replacement may also match |
| `[3,1,2]` | 9 | `[1,2,3]` in any order | No removals |
| `[0,1,2,2,3,0,4,2]` | 2 | `[0,0,1,3,4]` in any order | Keep duplicate survivors |

The [fixtures](tests/cases.json) and [Java harness](tests/Test.java) check the return count and compare the kept values after sorting the returned prefix. Generated tests include every array of lengths 0–6 over 0 through 2, with targets from 0 through 3.

## Common beginner mistakes

- Advancing after a replacement without checking the new value.
- Checking every slot after the returned prefix. Those positions are outside the answer.
- Removing duplicates among survivors. Every occurrence of a nonmatching value should stay.
- Sorting the active values when the caller needs original order. Forward compaction keeps that order.

## Interview follow-up questions

- **How would you keep the original order?** Use the accepted submission's read and write indexes to copy survivors left to right.
- **Which approach writes less when almost everything survives?** Tail replacement generally writes only for matching positions, while forward compaction can skip writes only where the read and write positions coincide.
- **How would you remove values satisfying a condition instead of equality?** Replace the equality test with a predicate and preserve the same active-range rule.

## Related practice problems

- [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) (Easy) also returns a prefix length, with sorted order required.
- [Move Zeroes](https://leetcode.com/problems/move-zeroes/) (Easy) compacts survivors in order and fills the remainder with zeroes.

## Quick revision notes

- Return the number of nonmatching values, not a new array.
- Choose forward compaction for stable order or tail replacement when order is flexible.
- A tail replacement must be checked before advancing the index.
